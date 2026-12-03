package fr.fms.springshopjpa;


import fr.fms.springshopjpa.business.ArticleService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;



@Component
public class DemoRunner implements CommandLineRunner {

    private final ArticleService articleService;

    public DemoRunner(ArticleService articleService){

        this.articleService = articleService;
    }



    /**
     * Callback used to run the bean.
     *
     * @param args incoming main method arguments
     * @throws Exception on error
     */
    @Override
    public void run(String... args) throws Exception {
        articleService.addArticle(
                "Clavier sans fil Azerty Apple Magic Keyboard Blanc ",
                "Apple",
                "Le Magic Keyboard vous garantit une frappe d’un confort et d’une précision remarquables sur Mac ou Apple Vision Pro. Sans fil et rechargeable, il intègre une batterie longue durée et fonctionne environ un mois ou plus entre deux charges. Il s’associe automatiquement à votre Mac, pour que vous puissiez vous mettre au travail sans attendre. Il est doté d’un port USB C et s’accompagne d’un câble de charge USB C tissé qui vous permet de le jumeler et de le recharger en le branchant sur un port USB C de votre Mac.",
                119.00,
                "Matériel informatique"
        );
    }
}
