package com.rainbowcondogames.app.patches

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.InstructionLocation.MatchAfterImmediately
import app.morphe.patcher.fieldAccess
import app.morphe.patcher.literal
import app.morphe.patcher.methodCall
import app.morphe.patcher.opcode
import app.morphe.patcher.string
import com.android.tools.smali.dexlib2.AccessFlags
import com.android.tools.smali.dexlib2.Opcode

/**
 * Fingerprints for Rainbow Condo Game (com.rainbowcondogames.app)
 * Target version: 0.1.0 (versionCode 16)
 */

/**
 * Fingerprint for GameAds.getsAds(String, String) method
 * This method checks if the user should see ads by calling /api/auth/me
 * and checking the badge field against AD_FREE list.
 *
 * Signature: static boolean getsAds(String str, String str2)
 * Returns: true = show ads, false = no ads
 */
object GetsAdsFingerprint : Fingerprint(
    definingClass = "Lcom/rainbowcondogames/app/GameAds;",
    name = "getsAds",
    accessFlags = listOf(AccessFlags.STATIC),
    returnType = "Z",
    parameters = listOf("Ljava/lang/String;", "Ljava/lang/String;"),
    filters = listOf(
        // Filter 1: The most unique string in this method - the API endpoint
        string("/api/auth/me"),
        // Filter 2: Badge field extraction
        string("badge"),
        // Filter 3: HttpURLConnection.setRequestProperty call - verified in smali
        methodCall(
            definingClass = "Ljava/net/HttpURLConnection;",
            name = "setRequestProperty"
        ),
    )
)

/**
 * Fingerprint for GameAds.mightShow(Context, String, String) method
 * This method checks if ads might be shown based on various conditions.
 *
 * Signature: static boolean mightShow(Context context, String str, String str2)
 * Returns: true = might show ads, false = definitely no ads
 */
object MightShowFingerprint : Fingerprint(
    definingClass = "Lcom/rainbowcondogames/app/GameAds;",
    name = "mightShow",
    accessFlags = listOf(AccessFlags.STATIC),
    returnType = "Z",
    parameters = listOf("Landroid/content/Context;", "Ljava/lang/String;", "Ljava/lang/String;"),
    filters = listOf(
        // Filter 1: Look for "spectate=" string check
        string("spectate="),
        // Filter 2: Look for contains method call on String
        methodCall(
            definingClass = "Ljava/lang/String;",
            name = "contains"
        ),
        // Filter 3: Look for lowMemory method call
        methodCall(
            definingClass = "Lcom/rainbowcondogames/app/GameAds;",
            name = "lowMemory"
        ),
    )
)