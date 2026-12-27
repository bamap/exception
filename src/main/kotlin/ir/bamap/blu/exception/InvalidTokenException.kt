package ir.bamap.blu.exception

open class InvalidTokenException(
    title: String = "{blu.invalid-token.title}",
    message: String = "{blu.invalid-token}.message",
    args: Map<String, Any?> = emptyMap(),
) : BluException(401, title, message, args)
