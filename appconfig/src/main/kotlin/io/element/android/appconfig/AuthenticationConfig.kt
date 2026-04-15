/*
 * Copyright (c) 2025 Element Creations Ltd.
 * Copyright 2023-2025 New Vector Ltd.
 *
 * SPDX-License-Identifier: AGPL-3.0-only OR LicenseRef-Element-Commercial.
 * Please see LICENSE files in the repository root for full details.
 */

package io.element.android.appconfig

object AuthenticationConfig {
    /**
     * Default Hermes account provider URL (web UI and client discovery entry point).
     */
    const val DEFAULT_ACCOUNT_PROVIDER_URL = "https://chat.hermesapp.live"

    /**
     * When false, the app is locked to [DEFAULT_ACCOUNT_PROVIDER_URL] only. Server selection UI is hidden.
     */
    const val ALLOW_SERVER_SELECTION = false

    /**
     * URL opened when the user taps "read more" for sliding sync compatibility messaging.
     */
    const val SLIDING_SYNC_READ_MORE_URL = "https://chat.hermesapp.live"

    /**
     * Force a sliding sync proxy url, if not null, the proxy url in the .well-known file will be ignored.
     */
    val SLIDING_SYNC_PROXY_URL: String? = null
}
