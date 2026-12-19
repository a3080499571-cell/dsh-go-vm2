package io.github.ccch1mneyyy.dsh_app.vm

import android.content.Context
import android.content.Intent
import io.flutter.embedding.engine.plugins.FlutterPlugin
import io.flutter.plugin.common.MethodCall
import io.flutter.plugin.common.MethodChannel
import com.hexadecinull.vineos.MainActivity

/** M1 stub for MethodChannel dsh/android_vm. */
class VmPlugin : FlutterPlugin, MethodChannel.MethodCallHandler {
    private lateinit var context: Context
    private lateinit var channel: MethodChannel

    override fun onAttachedToEngine(binding: FlutterPlugin.FlutterPluginBinding) {
        context = binding.applicationContext
        channel = MethodChannel(binding.binaryMessenger, "dsh/android_vm")
        channel.setMethodCallHandler(this)
    }

    override fun onDetachedFromEngine(binding: FlutterPlugin.FlutterPluginBinding) {
        channel.setMethodCallHandler(null)
    }

    override fun onMethodCall(call: MethodCall, result: MethodChannel.Result) {
        when (call.method) {
            "status" -> result.success(
                mapOf(
                    "ok" to true,
                    "engine" to "stub",
                    "service" to "startRequested",
                    "message" to "M1: VM engine stub (no engine ported yet)",
                )
            )
            "openScreen" -> {
                try {
                    val intent = Intent(context, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    context.startActivity(intent)
                    result.success(true)
                } catch (e: Throwable) {
                    result.error("open_failed", e.message, null)
                }
            }
            else -> result.notImplemented()
        }
    }
}
