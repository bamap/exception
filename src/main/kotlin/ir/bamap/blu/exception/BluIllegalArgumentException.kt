package ir.bamap.blu.exception

class BluIllegalArgumentException(
    title: String ="{blu.illegal-argument.title}",
    message: String = "{blu.illegal-argument.message}",
    args: Map<String, Any?> = emptyMap(),
): BluException(400, title, message, args) {
}