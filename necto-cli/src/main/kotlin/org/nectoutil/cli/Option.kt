package org.nectoutil.cli

class Option @JvmOverloads constructor(
    val name: String,
    val description: String = "",
    val default: String = "",
) {
    var value: String = default
        internal set
}
