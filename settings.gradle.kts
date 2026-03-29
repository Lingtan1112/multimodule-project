rootProject.name = "multimodule-project"

include("services:gateway-service")
include("services:auth-service")
include("shared:common-security")
include("shared:common-security-reactive")
include("shared:common-utils")
include("services:monitoring-server")
include("shared:common-exception-handler")