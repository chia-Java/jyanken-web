package jp.co.wp.sample.ensyuu;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

@Controller
@SessionAttributes("game")
public class JyankenController {

    @ModelAttribute("game")
    public JyankenGame setUpGame() {
        return new JyankenGame();
    }

    @GetMapping("/jankens")
    public String index() {
        return "jankengame";
    }

    @PostMapping("/jankens/play")
    public String play(@RequestParam("hand") String hand, @ModelAttribute("game") JyankenGame game) {
        game.playRound(hand);
        return "jankengame";
    }

    @PostMapping("/jankens/reset")
    public String reset(@ModelAttribute("game") JyankenGame game) {
        game.reset();
        return "jankengame";
    }
}
