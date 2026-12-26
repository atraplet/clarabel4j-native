// SPDX-FileCopyrightText: Uster Metrics GmbH
// SPDX-License-Identifier: Apache-2.0
package com.ustermetrics.clarabel4j_native;

import static org.junit.jupiter.api.condition.OS.LINUX;
import static org.junit.jupiter.api.condition.OS.WINDOWS;

import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledOnOs;
import org.scijava.nativelib.NativeLoader;

class LoadLibraryTest {

    @Test
    void loadLibrary() throws IOException {
        NativeLoader.loadLibrary("clarabel_c");
    }

    @Test
    @EnabledOnOs({LINUX, WINDOWS})
    void loadMklLibrary() throws IOException {
        NativeLoader.loadLibrary("clarabel_c_mkl");
    }
}
