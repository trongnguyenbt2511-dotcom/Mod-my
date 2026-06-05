package dlindustries.vigillant.system.module;

import dlindustries.vigillant.system.event.EventManager;
import dlindustries.vigillant.system.event.events.ButtonListener;
import dlindustries.vigillant.system.module.modules.sword.*;
import dlindustries.vigillant.system.module.modules.pot.*;
import dlindustries.vigillant.system.module.modules.crystal.*;
import dlindustries.vigillant.system.module.modules.mace.*;
import dlindustries.vigillant.system.module.modules.optimizer.*;
import dlindustries.vigillant.system.module.modules.render.*;
import dlindustries.vigillant.system.module.modules.client.*;
import java.util.ArrayList;
import java.util.List;

public class ModuleManager implements ButtonListener {
    private List<Module> modules;

    public ModuleManager() {
        modules = new ArrayList<>();
        addModules();
        addKeybinds();
    }

    private void addModules() {
        modules.add(new TriggerBot());
        modules.add(new AutoPotRefill());
        modules.add(new AutoWTap());
        modules.add(new ShieldDisabler());
        modules.add(new AutoJumpReset());
        modules.add(new DoubleAnchor());
        modules.add(new AnchorMacro());
        modules.add(new AutoCrystal());
        modules.add(new DtapSetup());
        modules.add(new AutoInventoryTotem());
        modules.add(new KeyPearl());
        modules.add(new BreachSwap());
        modules.add(new DiveBomber());
        modules.add(new FireworkMacro());
        modules.add(new KeyWindCharge());
        modules.add(new Prevent());
        modules.add(new AutoXP());
        modules.add(new NoJumpDelay());
        modules.add(new CrystalOptimizer());
        modules.add(new NoMissDelay());
        modules.add(new NoBreakDelay());
        modules.add(new PackSpoof());
        modules.add(new Sprint());
        modules.add(new CameraOptimizer());
        modules.add(new PlacementOptimizer());
        modules.add(new HitOptimizer());
        modules.add(new HUD());
        modules.add(new NoBounce());
        modules.add(new TargetHud());
        modules.add(new ClickGUI());
        modules.add(new SelfDestruct());
    }

    public List<Module> getEnabledModules() {
        return modules.stream()
                .filter(Module::isEnabled)
                .toList();
    }

    public List<Module> getModules() {
        return modules;
    }

    public List<Module> getModulesInCategory(Category category) {
        return modules.stream()
                .filter(m -> m.getCategory() == category)
                .toList();
    }

    public <T extends Module> T getModule(Class<T> moduleClass) {
        return (T) modules.stream()
                .filter(moduleClass::isInstance)
                .findFirst()
                .orElse(null);
    }

    @Override
    public void onButtonPress(ButtonEvent event) {
        int button = event.getButton();
        if (button == 46 && System.isDestroying()) {
            modules.stream()
                    .filter(m -> m.getCategory() == Category.OPTIMIZER)
                    .forEach(m -> m.toggle());
        }
    }
}
