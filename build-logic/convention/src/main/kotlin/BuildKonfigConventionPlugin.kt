import com.android.build.gradle.internal.cxx.configure.gradleLocalProperties
import com.codingfeline.buildkonfig.compiler.FieldSpec
import com.codingfeline.buildkonfig.gradle.BuildKonfigExtension
import com.ugo.starterapp.convention.pathToPackageName
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure

class BuildKonfigConventionPlugin: Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            with(pluginManager) {
                apply("com.codingfeline.buildkonfig")
            }

            extensions.configure<BuildKonfigExtension>() {
                packageName = target.pathToPackageName()
                defaultConfigs {
                    val apiKey =
                        gradleLocalProperties(rootDir, rootProject.providers)
                            .getProperty("API_KEY")
                            ?: throw IllegalStateException("API_KEY not found in local.properties file")
                    val baseUrlDebug =
                        gradleLocalProperties(rootDir, rootProject.providers)
                            .getProperty("BASE_URL_DEBUG")
                            ?: throw IllegalStateException("BASE_URL_DEBUG not set")
                    val baseUrlProd =
                        gradleLocalProperties(rootDir, rootProject.providers)
                            .getProperty("BASE_URL_PROD")
                            ?: throw IllegalStateException("BASE_URL_PROD not set")

                    buildConfigField(FieldSpec.Type.STRING, "API_KEY", apiKey)
                    buildConfigField(FieldSpec.Type.STRING, "BASE_URL_DEBUG", baseUrlDebug)
                    buildConfigField(FieldSpec.Type.STRING, "BASE_URL_PROD", baseUrlProd)
                }
            }
        }
    }
}