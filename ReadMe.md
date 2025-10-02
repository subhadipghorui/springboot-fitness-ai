 ## Key cloak setup

1. run docker image
2. goto /admin
3. create a new realms -
   - Enter Realm name
   - Create new client 
     - Enter ID
     - Goto to Capability config -> enable Direct access grants
     - Valid redirect URIs -> frontend app uri (http://localhost:5173)
     - Web origins -> frontend app uri (http://localhost:5173)
   - Save
4. Goto Realm settings and add OpenID Endpoint Configuration to show the api doc

## Res
```json
{
  "issuer": "http://0.0.0.0:8181/realms/fitness-app",
  "authorization_endpoint": "http://0.0.0.0:8181/realms/fitness-app/protocol/openid-connect/auth",
  "token_endpoint": "http://0.0.0.0:8181/realms/fitness-app/protocol/openid-connect/token",
  "introspection_endpoint": "http://0.0.0.0:8181/realms/fitness-app/protocol/openid-connect/token/introspect",
  "userinfo_endpoint": "http://0.0.0.0:8181/realms/fitness-app/protocol/openid-connect/userinfo",
  "end_session_endpoint": "http://0.0.0.0:8181/realms/fitness-app/protocol/openid-connect/logout",
  "frontchannel_logout_session_supported": true,
  "frontchannel_logout_supported": true,
  "jwks_uri": "http://0.0.0.0:8181/realms/fitness-app/protocol/openid-connect/certs",
  "check_session_iframe": "http://0.0.0.0:8181/realms/fitness-app/protocol/openid-connect/login-status-iframe.html"

}
```