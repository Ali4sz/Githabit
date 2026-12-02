package dev.ali4sz.githabit

import androidx.test.platform.app.InstrumentationRegistry
import dev.ali4sz.githabit.data.*
import dev.ali4sz.githabit.fixtures.LongHistoryFixture
import dev.ali4sz.githabit.fixtures.verifyDisposableDevice
import org.junit.Assert.assertEquals
import org.junit.Test

/** Ends before host launches the normal app process; no fixtures or sampler ship in the APK. */
class StandaloneFixturePreparationTest {
    @Test fun prepareLongHistoryForStandaloneReadinessSampling() {
        verifyDisposableDevice()
        val store = WorkspaceStore(InstrumentationRegistry.getInstrumentation().targetContext)
        store.load()
        assertEquals(WriteOutcome.Committed, store.replaceVerified(LongHistoryFixture.create()))
    }
}
