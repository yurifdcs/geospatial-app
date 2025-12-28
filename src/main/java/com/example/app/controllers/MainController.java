import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MainController {

    @Autowired
    private RouteService routeService;
    
    @Autowired
    private CostService costService;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("defaultOrigin", "São Paulo, SP");
        model.addAttribute("defaultDestination", "Fortaleza, CE");
        return "dashboard";
    }

    @PostMapping("/calculate")
    public String calculateRoute(
        @RequestParam String origin,
        @RequestParam String destination,
        @RequestParam double consumption,
        @RequestParam double fuelPrice,
        Model model
    ) {
        RouteDetails routeDetails = routeService.calculateRoute(origin, destination);
        double estimatedCost = costService.calculateFuelCost(
            routeDetails.getDistanceKm(),
            consumption,
            fuelPrice
        );

        model.addAttribute("distance", routeDetails.getDistanceKm());
        model.addAttribute("duration", routeDetails.getEstimatedTimeHours());
        model.addAttribute("estimatedCost", estimatedCost);
        
        return "dashboard";
    }

    @GetMapping("/route")
    public String showRoute(Model model) {
        model.addAttribute("stops", routeService.getStops());
        return "route";
    }

    @GetMapping("/checklist")
    public String showChecklist() {
        return "checklist";
    }

    @GetMapping("/logbook")
    public String showLogbook() {
        return "logbook";
    }

    @GetMapping("/costs")
    public String showCosts() {
        return "costs";
    }
}