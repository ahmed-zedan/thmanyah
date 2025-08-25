import com.thmanyah.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.apply
import org.gradle.kotlin.dsl.dependencies

class NetworkConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            dependencies {
                "implementation"(libs.findLibrary("ktor-client-core").get())
                "implementation"(libs.findLibrary("ktor-client-okhttp").get())
                "implementation"(libs.findLibrary("ktor-client-content-negotiation").get())
                "implementation"(libs.findLibrary("ktor-serialization-kotlinx-json").get())
                "implementation"(libs.findLibrary("ktor-client-logging").get())
            }
        }
    }
}
