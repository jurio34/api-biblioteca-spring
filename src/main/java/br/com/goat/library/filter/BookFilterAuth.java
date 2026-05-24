package br.com.goat.library.filter;

import java.io.IOException;
import java.util.Base64;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import at.favre.lib.crypto.bcrypt.BCrypt;
import br.com.goat.library.user.IUserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class BookFilterAuth extends OncePerRequestFilter {
    
    @Autowired
    private IUserRepository  userRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
        throws ServletException, IOException {
    var servletPath = request.getServletPath();

    // 1. Ajuste o IF para incluir as rotas de biblioteca E de empréstimos
    if (servletPath.startsWith("/library/") || servletPath.startsWith("/emprestimos/")) {

        var authorization = request.getHeader("Authorization");
        
        if (authorization == null) {
            response.sendError(401, "Autorização ausente");
            return;
        }

        var authEncoded = authorization.substring("Basic".length()).trim();
        byte[] authDecoded = Base64.getDecoder().decode(authEncoded);
        var authString = new String(authDecoded);
        String[] credentials = authString.split(":");
        String username = credentials[0];
        String password = credentials[1];

        var user = this.userRepository.findByUsername(username);

        if (user == null) {
            response.sendError(401, "Usuário não encontrado");
        } else {
            var passwordVerify = BCrypt.verifyer().verify(password.toCharArray(), user.getPassword());
            if (passwordVerify.verified) {
                
                // 2. A PEÇA CHAVE: Salva o ID no request para o Controller usar
                request.setAttribute("idUser", user.getId()); 
                
                filterChain.doFilter(request, response);
            } else {
                response.sendError(401, "Senha incorreta");
            }
        }
    } else {
        filterChain.doFilter(request, response);
    }
}
  
    
}
