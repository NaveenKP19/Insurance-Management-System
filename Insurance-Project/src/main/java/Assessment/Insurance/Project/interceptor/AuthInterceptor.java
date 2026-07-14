package Assessment.Insurance.Project.interceptor;

import Assessment.Insurance.Project.enums.Role;
import Assessment.Insurance.Project.exception.ForbiddenException;
import Assessment.Insurance.Project.exception.UnauthorizedException;
import Assessment.Insurance.Project.util.TokenValidator;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    private static final String TOKEN_HEADER = "X-Auth-Token";

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) {

        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            response.setStatus(HttpServletResponse.SC_OK);
            return true;
        }

        String token = request.getHeader(TOKEN_HEADER);

        Role role = TokenValidator.validateToken(token);

        if (role == null) {
            throw new UnauthorizedException("Invalid or missing X-Auth-Token.");
        }

        if ("DELETE".equalsIgnoreCase(request.getMethod())
                && role == Role.AGENT) {

            throw new ForbiddenException(
                    "Only ADMIN can perform DELETE operations.");
        }

        return true;
    }
}