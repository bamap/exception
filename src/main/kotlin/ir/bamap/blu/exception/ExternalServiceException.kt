package ir.bamap.blu.exception

open class ExternalServiceException(
    statusCode: Int,
    open val serviceName: String,
    open val response: Map<String, Any?>,
    title: String = "{blu.external-service.error.title}",
    message: String = "{blu.external-service.error.message}",
) : BluException(
    statusCode, title, message,
    mapOf("serviceName" to serviceName, "response" to response)
)
