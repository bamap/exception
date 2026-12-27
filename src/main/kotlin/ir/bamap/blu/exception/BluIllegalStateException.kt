package ir.bamap.blu.exception

class BluIllegalStateException(
    title: String = "{blu.illegal-state.title}",
    message: String = "{blu.illegal-state.message}",
    args: Map<String, Any?> = emptyMap(),
): BluException(400, title, message, args) {
}