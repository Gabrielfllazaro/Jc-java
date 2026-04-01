package br.senac.sp.batalha;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class BatalhaController {

    private Jogador jogador;
    private Jogador inimigo;

    @GetMapping
    public String index() {
        jogador = null;
        inimigo = null;
        return "index";
    }

    // Criar jogador do usuário — vida sempre 100
    @PostMapping("jogador")
    public String criarJogador(String nome, int ataque, int defesa, Model model) {
        jogador = new Jogador(nome, ataque, defesa); // vida = 100
        return "redirect:batalha";
    }

    @GetMapping("batalha")
    public String batalha(Model model) {

        if (jogador == null) {
            return "redirect:/";
        }

        if (inimigo == null) {
            inimigo = Jogador.criarInimigoAleatorio(); // inimigo aleatório
        }

        model.addAttribute("jogador", jogador);
        model.addAttribute("inimigo", inimigo);

        return "batalha";
    }

    @PostMapping("turno")
    public String turno(Model model) {
        model.addAttribute("jogador", jogador);
        model.addAttribute("inimigo", inimigo);
        return "batalha";
    }

    @PostMapping("batalha")
    public String batalha(RedirectAttributes redirect) {
        String msg = "";

        // jogador ataca inimigo
        msg += jogador.atacar(inimigo) + "<br>";

        // inimigo ataca jogador se ainda estiver vivo
        if (inimigo.getVida() > 0) {
            msg += inimigo.atacar(jogador);
        }

        redirect.addFlashAttribute("msg", msg);
        return "redirect:batalha";
    }
}