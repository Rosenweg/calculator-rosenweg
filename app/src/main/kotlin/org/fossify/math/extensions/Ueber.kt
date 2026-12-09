package org.fossify.math.extensions

import android.app.Activity
import android.content.Intent
import org.fossify.commons.activities.AboutActivity
import org.fossify.commons.activities.BaseSimpleActivity
import org.fossify.commons.compose.theme.getAppIconIds
import org.fossify.commons.helpers.APP_FAQ
import org.fossify.commons.helpers.APP_ICON_IDS
import org.fossify.commons.helpers.APP_LICENSES
import org.fossify.commons.helpers.APP_NAME
import org.fossify.commons.helpers.APP_VERSION_NAME
import org.fossify.commons.helpers.LICENSE_AUTOFITTEXTVIEW
import org.fossify.commons.helpers.LICENSE_EVALEX
import org.fossify.commons.helpers.SHOW_FAQ_BEFORE_MAIL
import org.fossify.commons.models.FAQItem
import org.fossify.math.BuildConfig
import org.fossify.math.R

/**
 * Ueber-Seite der App (Lizenzen und FAQ wie bisher). Aufgerufen aus dem Menue der Hauptansicht und
 * aus dem Rosenweg-Abschnitt der Einstellungen (Compose: RosenwegAbschnitt). Die Einstellungen sind
 * keine BaseSimpleActivity, darum dieselben Extras wie BaseSimpleActivity.startAboutActivity direkt.
 */
fun Activity.launchAbout() {
    val licenses = LICENSE_AUTOFITTEXTVIEW or LICENSE_EVALEX

    val faqItems = arrayListOf(
        FAQItem(R.string.faq_1_title, R.string.faq_1_text),
        FAQItem(
            title = org.fossify.commons.R.string.faq_1_title_commons,
            text = org.fossify.commons.R.string.faq_1_text_commons
        ),
        FAQItem(
            title = org.fossify.commons.R.string.faq_4_title_commons,
            text = org.fossify.commons.R.string.faq_4_text_commons
        )
    )

    if (resources.getBoolean(org.fossify.commons.R.bool.is_google_play_build)) {
        faqItems.add(
            FAQItem(
                title = org.fossify.commons.R.string.faq_2_title_commons,
                text = org.fossify.commons.R.string.faq_2_text_commons
            )
        )
        faqItems.add(
            FAQItem(
                title = org.fossify.commons.R.string.faq_6_title_commons,
                text = org.fossify.commons.R.string.faq_6_text_commons
            )
        )
    }

    val iconIds = (this as? BaseSimpleActivity)?.getAppIconIDs() ?: getAppIconIds()
    Intent(applicationContext, AboutActivity::class.java).apply {
        putIntegerArrayListExtra(APP_ICON_IDS, iconIds)
        putExtra(APP_NAME, getString(R.string.app_name))
        putExtra(APP_LICENSES, licenses)
        putExtra(APP_VERSION_NAME, BuildConfig.VERSION_NAME)
        putExtra(APP_FAQ, faqItems)
        putExtra(SHOW_FAQ_BEFORE_MAIL, true)
        startActivity(this)
    }
}
