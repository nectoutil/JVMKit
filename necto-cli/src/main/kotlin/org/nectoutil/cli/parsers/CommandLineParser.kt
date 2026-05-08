package org.nectoutil.cli.parsers

object CommandLineParser {
    fun tokenize(
        commandLine: String,
        filename: String = "",
        localization: Localization = defaultLocalization,
    ): List<String> {
        return shlex(filename, commandLine, localization)
    }
}