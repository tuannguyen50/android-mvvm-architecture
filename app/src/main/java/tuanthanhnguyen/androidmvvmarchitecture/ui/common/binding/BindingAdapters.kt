/*
 * Copyright (C) 2017 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

// Tuan Thanh Nguyen modified this file.

package tuanthanhnguyen.androidmvvmarchitecture.ui.common.binding

import android.text.method.LinkMovementMethod
import android.view.View
import androidx.appcompat.widget.AppCompatTextView
import androidx.core.text.HtmlCompat
import androidx.databinding.BindingAdapter
import tuanthanhnguyen.androidmvvmarchitecture.R

object BindingAdapters {

    @JvmStatic
    @BindingAdapter("visibleGone")
    fun showHide(view: View, show: Boolean) {
        view.visibility = if (show) View.VISIBLE else View.GONE
    }

    @JvmStatic
    @BindingAdapter("name", "userUrl", "baseUnsplashUrl", "utmParams")
    fun userAttribution(
        appCompatTextView: AppCompatTextView,
        name: String?,
        userUrl: String?,
        baseUnsplashUrl: String,
        utmParams: String
    ) {
        if (name.isNullOrEmpty() || userUrl.isNullOrEmpty()) return

        val userUrlWithUtmParams = "$userUrl$utmParams"
        val unsplashUrlWithUtmParams = "$baseUnsplashUrl/$utmParams"

        val photoByUserHtmlText = appCompatTextView.context.getString(
            R.string.user_attribution,
            userUrlWithUtmParams,
            name,
            unsplashUrlWithUtmParams
        )

        appCompatTextView.text = HtmlCompat.fromHtml(
            photoByUserHtmlText,
            HtmlCompat.FROM_HTML_MODE_LEGACY
        )
        appCompatTextView.movementMethod = LinkMovementMethod.getInstance()
    }
}