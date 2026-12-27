package ir.bamap.blu.exception

open class ExternalServiceApiAccessDeniedException(
    statusCode: Int = 500,
    serviceName: String,
    response: Map<String, Any?>,
    title: String = "{blu.external-service.access-denied.title}",
    message: String = "{blu.external-service.access-denied.message}"
) : ExternalServiceException(statusCode, serviceName, response, title, message)
