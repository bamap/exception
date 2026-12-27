package ir.bamap.blu.exception

open class ExternalServiceApiNotFoundException(
    statusCode: Int = 500,
    serviceName: String,
    response: Map<String, Any?>,
    title: String = "{blu.external-service.not-found.title}",
    message: String = "{blu.external-service.not-found.message}"
) : ExternalServiceException(statusCode, serviceName, response, title, message)
