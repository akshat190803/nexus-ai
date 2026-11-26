#!/bin/sh
# Source this file from a shell with Homebrew on PATH.
nexusai_use_homebrew_toolchain() {
    local java_prefix python_prefix java_home python_bin

    java_prefix=$(brew --prefix openjdk@21) || return 1
    python_prefix=$(brew --prefix python@3.13) || return 1
    java_home="$java_prefix/libexec/openjdk.jdk/Contents/Home"
    python_bin="$python_prefix/libexec/bin"

    if [ ! -x "$java_home/bin/javac" ] || [ ! -x "$python_bin/python3" ]; then
        printf '%s\n' 'Install the NexusAI toolchain with brew install openjdk@21 python@3.13.' >&2
        return 1
    fi

    export JAVA_HOME="$java_home"
    case "$PATH" in
        "$JAVA_HOME/bin:$python_bin:"*) ;;
        *) export PATH="$JAVA_HOME/bin:$python_bin:$PATH" ;;
    esac
}

nexusai_use_homebrew_toolchain
