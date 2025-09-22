package com.automation.base.testng

import java.sql.DriverManager.println

public final class TestRunner public constructor() {
    public fun getSuite(fileName: kotlin.String): kotlin.String {
        return "Suite file: $fileName"
    }
    public fun runSuite(nameSuite: kotlin.String?): kotlin.Unit {
        if (nameSuite == null) {
            throw IllegalArgumentException("Suite name cannot be null")
        }
        println("Running suite: $nameSuite")
    }
}

