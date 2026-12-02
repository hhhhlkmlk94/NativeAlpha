package com.cylonid.nativealpha

import android.content.Context
import android.content.res.Configuration
import androidx.test.core.app.ApplicationProvider
import com.cylonid.nativealpha.util.LocaleUtils
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import java.util.Locale

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class LocalizationUnitTest {
    @Test
    fun simplifiedChineseResourcesResolveCorrectly() {
        val baseContext = ApplicationProvider.getApplicationContext<Context>()
        val config = Configuration(baseContext.resources.configuration)
        config.setLocale(Locale.SIMPLIFIED_CHINESE)
        val zhContext = baseContext.createConfigurationContext(config)

        assertEquals(baseContext.getString(R.string.app_name), zhContext.getString(R.string.app_name))
        assertEquals("设置", zhContext.getString(R.string.action_settings))
        assertEquals("全局设置", zhContext.getString(R.string.global_settings))
        assertEquals("Built-in PDF viewer", baseContext.getString(R.string.pref_pdf_viewer_title))
        assertEquals("内置 PDF 阅读器", zhContext.getString(R.string.pref_pdf_viewer_title))
    }

    @Test
    fun localeUtilsMapsChineseToZhErrorAsset() {
        val prev = Locale.getDefault()
        try {
            Locale.setDefault(Locale.SIMPLIFIED_CHINESE)
            assertEquals("zh", LocaleUtils.fileEnding)
            val assets = ApplicationProvider.getApplicationContext<Context>().assets
            val errorFiles = assets.list("errorSite")?.toList().orEmpty()
            assertTrue(errorFiles.contains("error_zh.html"))
        } finally {
            Locale.setDefault(prev)
        }
    }
}
