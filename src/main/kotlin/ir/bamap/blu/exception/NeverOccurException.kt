package ir.bamap.blu.exception

open class NeverOccurException(
    placeId: String,
    title: String = "{blu.never-occur.title}",
    message: String = "{blu.never-occur.message}",
    args: Map<String, Any?> = emptyMap(),
) : LogicalException(placeId, title, message, args)