package com.YouTubem1.user.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class DebugController {

    @GetMapping("/debug-auth")
    public ResponseEntity<?> debugAuth() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth == null) {
            return ResponseEntity.status(401).body("No Authentication found");
        }

        return ResponseEntity.ok(Map.of(
                "email", auth.getName(), // email from JWT sub claim
                "authorities", auth.getAuthorities()));
    }
}

// @RestController
// @RequestMapping("/debug")
// public class DebugController {
    
//     @GetMapping("/inspect-token")
//     public Map<String, Object> inspectToken(@RequestHeader("Authorization") String authHeader) {
//         String token = authHeader.substring(7);
//         Claims claims = Jwts.parserBuilder()
//                 .setSigningKey(Keys.hmacShaKeyFor("your-256-bit-secret-your-256-bit-secret".getBytes()))
//                 .build()
//                 .parseClaimsJws(token)
//                 .getBody();
        
//         return new HashMap<>() {{
//             put("subject", claims.getSubject());
//             put("roles", claims.get("roles"));
//             put("allClaims", claims);
//         }};
//     }
// }
