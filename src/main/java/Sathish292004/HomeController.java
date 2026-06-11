package Sathish292004;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HomeController {

    @ModelAttribute("course")
    public String corcename(){
        return "Java";
    }

    @RequestMapping("/")
    public String home(){
        System.out.println("Home Called ");
        return "index";
    }

    @RequestMapping("add")
    public ModelAndView add(@RequestParam("num1") int num, @RequestParam("num2") int num2, ModelAndView mv) {

        int result = num + num2;
        mv.addObject("result", result);
        mv.setViewName("result");

        return mv;
    }

        @RequestMapping("addAlien")
        public String addAlien(@ModelAttribute Alien alien){

//            Alien alien = new Alien();
//            alien.setAid(aid);
//            alien.setAname(aname);



            return "result";
    }
}
