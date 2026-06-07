package com.pasnormalstudios;

import org.junit.platform.suite.api.*;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("com/pasnormalstudios/features")
public class RunTests {
}
