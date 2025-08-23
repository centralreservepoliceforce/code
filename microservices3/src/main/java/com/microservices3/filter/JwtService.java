package com.microservices3.filter;

import org.springframework.stereotype.Service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;

@Service
public class JwtService {

	private static final String SECRET_KEY="secret12345";
	@SuppressWarnings("unused")
	private static final long EXPIRATION_TIME=8640000;
	
	public String validateTokenAndRetrieveSubjetc(String token) {
		return JWT.require(Algorithm.HMAC256(SECRET_KEY))
				.build()
				.verify(token)
				.getSubject();
	}
}
