package org.nectoutil.cli.options

import javax.naming.Context

interface Option {
    fun metavar(context: Context): String?

    val names: Set<String>

    val eager: Boolean get() = false

    val hidden: Boolean
}

internal fun Option.getFinalValue(
    context: Context,
    invocations: List<OptionInvocation>,
    envvar: String?,
): List<OptionInvocation> {
    return when {
        eager || invocations.isNotEmpty() -> invocations
        context.readEnvvarBeforeValueSource -> {
            readEnvVar(context, envvar) ?: readValueSource(context)
        }

        else -> {
            readValueSource(context) ?: readEnvVar(context, envvar)
        }
    } ?: emptyList()
}