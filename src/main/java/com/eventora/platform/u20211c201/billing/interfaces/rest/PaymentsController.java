package com.eventora.platform.u20211c201.billing.interfaces.rest;

import com.eventora.platform.u20211c201.billing.application.commandservices.PaymentCommandService;
import com.eventora.platform.u20211c201.billing.application.queryservices.PaymentQueryService;
import com.eventora.platform.u20211c201.billing.domain.model.aggregates.Payment;
import com.eventora.platform.u20211c201.billing.domain.model.queries.GetPaymentByIdQuery;
import com.eventora.platform.u20211c201.billing.interfaces.rest.resources.CreatePaymentResource;
import com.eventora.platform.u20211c201.billing.interfaces.rest.resources.PaymentResource;
import com.eventora.platform.u20211c201.billing.interfaces.rest.transform.CreatePaymentCommandFromResourceAssembler;
import com.eventora.platform.u20211c201.billing.interfaces.rest.transform.PaymentResourceFromEntityAssembler;
import com.eventora.platform.u20211c201.shared.application.result.ApplicationError;
import com.eventora.platform.u20211c201.shared.application.result.Result;
import com.eventora.platform.u20211c201.shared.interfaces.rest.transform.ResponseEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

/**
 * REST controller that exposes the payment resources.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
@RestController
@RequestMapping(value = "/api/v1/payments", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Payments", description = "Payment management endpoints")
public class PaymentsController {
    private final PaymentCommandService paymentCommandService;
    private final PaymentQueryService paymentQueryService;

    /**
     * Constructor.
     *
     * @param paymentCommandService the {@link PaymentCommandService} instance
     * @param paymentQueryService   the {@link PaymentQueryService} instance
     */
    public PaymentsController(PaymentCommandService paymentCommandService, PaymentQueryService paymentQueryService) {
        this.paymentCommandService = paymentCommandService;
        this.paymentQueryService = paymentQueryService;
    }

    /**
     * Creates a new payment.
     *
     * @param resource the {@link CreatePaymentResource} instance
     * @return the {@link PaymentResource} for the created payment, or a problem detail on failure
     */
    @PostMapping
    @Operation(
            summary = "Create a new payment",
            description = "Registers the payment of a ticket. The ticket must exist, must not have a payment yet and the amount must match its price. The card number is hashed and never stored.")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Payment created successfully",
                    content = @Content(schema = @Schema(implementation = PaymentResource.class))
            ),
            @ApiResponse(responseCode = "400", description = "Invalid input data, unknown ticket, duplicated payment or amount that does not match the ticket price")
    })
    public ResponseEntity<?> createPayment(@Valid @RequestBody CreatePaymentResource resource) {
        var createPaymentCommand = CreatePaymentCommandFromResourceAssembler.toCommandFromResource(resource);
        var result = paymentCommandService.handle(createPaymentCommand)
                .flatMap(paymentId -> paymentQueryService.handle(new GetPaymentByIdQuery(paymentId))
                        .<Result<Payment, ApplicationError>>map(Result::success)
                        .orElseGet(() -> Result.failure(ApplicationError.notFound("Payment", paymentId.toString()))));

        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                PaymentResourceFromEntityAssembler::toResourceFromEntity,
                HttpStatus.CREATED
        );
    }
}
