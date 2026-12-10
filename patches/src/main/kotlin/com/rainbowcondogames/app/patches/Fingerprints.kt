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
        // Filter 2: Authorization header string
        string("Authorization"),
        // Filter 3: Badge field extraction
        string("badge"),
        // Filter 4: Bearer token prefix
        string("Bearer "),
        // Filter 5: JSON account field
        string("account"),
        // Filter 6: JSONObject.optJSONObject call - unique to this method
        methodCall(
            definingClass = "Lorg/json/JSONObject;",
            name = "optJSONObject"
        ),
        // Filter 7: HttpURLConnection.setRequestProperty call - unique to this method
        methodCall(
            definingClass = "Ljava/net/HttpURLConnection;",
            name = "setRequestProperty"
        ),
        // Filter 8: URL.openConnection call - unique to this method
        methodCall(
            definingClass = "Ljava/net/URL;",
            name = "openConnection"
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
        // Filter 3: Look for isEmpty check
        methodCall(
            definingClass = "Ljava/lang/String;",
            name = "isEmpty"
        ),
        // Filter 4: Look for lowMemory method call
        methodCall(
            definingClass = "Lcom/rainbowcondogames/app/GameAds;",
            name = "lowMemory"
        ),
        // Filter 5: ActivityManager.getSystemService call
        methodCall(
            definingClass = "Landroid/content/Context;",
            name = "getSystemService"
        ),
        // Filter 6: ActivityManager.getMemoryInfo call
        methodCall(
            definingClass = "Landroid/app/ActivityManager;",
            name = "getMemoryInfo"
        ),
    )
)