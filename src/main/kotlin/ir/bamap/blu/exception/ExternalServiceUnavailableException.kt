package ir.bamap.blu.exception

open class ExternalServiceUnavailableException(open val serviceName: String) :
    BluException(
        503,
        "{blu.external-service.unavailable.title}", "{blu.external-service.unavailable.message}",
        mapOf("serviceName" to serviceName)
    )