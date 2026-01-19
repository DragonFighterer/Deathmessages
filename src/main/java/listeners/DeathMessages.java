package listeners;

import org.bukkit.Material;
import org.bukkit.entity.*;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.inventory.ItemStack;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.bukkit.World.Environment.THE_END;

public class DeathMessages implements Listener {

    private String m;
    private String name;
    private double random;
    private String attacker;
    private Entity attackerEntity;
    private String attackerItem;
    private ItemStack attackerItemType;

    @EventHandler
    public void onDeath(PlayerDeathEvent e){
        m = e.getDeathMessage();
        name = e.getEntity().getName();
        random = Math.round(Math.random() * 100);

        if(e.getEntity().getLastDamageCause() instanceof EntityDamageByEntityEvent edbe){
            attackerEntity = edbe.getDamager();
            attacker = attackerEntity.getName();
            if (attackerEntity instanceof Arrow) {
                attackerEntity = (Entity) ((Arrow) attackerEntity).getShooter();
                attacker = attackerEntity.getName();
            }
            if (edbe.getDamager() instanceof Player player){
                attackerItemType = player.getInventory().getItemInMainHand();
                attackerItem = attackerItemType.toString();
            } else if (edbe.getDamager() instanceof LivingEntity){

            }
        }
        if (attacker == null) {
            Pattern byPattern = Pattern.compile("by (\\S+)");
            Matcher byMatcher = byPattern.matcher(m);
            if (byMatcher.find()) {
                attacker = byMatcher.group(1);
            }
            Pattern escapePattern = Pattern.compile("to escape (\\S+)");
            Matcher escapeMatcher = escapePattern.matcher(m);
            if (escapeMatcher.find()) {
                attacker = escapeMatcher.group(1);
            }
        }

            if(m.equals(name + " drowned")){
                if(random < 50){
                    e.setDeathMessage(name + " forgot how to swim");
                }

                //fall damage
            } else if(m.equals(name + " fell from a high place")) {
                if (random < 16) {
                    e.setDeathMessage(name + " slipped and fell");
                } else if (random < 16*2) {
                    e.setDeathMessage((name + " went skydiving without a parachute"));
                } else if (random < 16*3){
                    e.setDeathMessage(name + "'s climbing gear broke");
                } else if (random < 16*4){
                    e.setDeathMessage(name + " missed the MLG");
                } else if (random < 16*5) {
                    e.setDeathMessage(name + " forgot to equip their elytra");
                }
            } else if (m.equals (name + " was doomed to fall by " + attacker)){
                if (random < 75 && attackerEntity instanceof Goat) {
                    e.setDeathMessage(name + " got send flying by a Goat");
                } else if (random == 99 && attackerEntity instanceof Goat){
                    e.setDeathMessage(name + " got send flying by the GOAT");
                }
                if (random < 50){
                    e.setDeathMessage(name + " was thrown off a cliff by " + attacker);
                }
            } else if (m.equals (name + " was doomed to fall by " + attacker + " using " + attackerItem)){
                if (random < 50) {
                    e.setDeathMessage(attacker + " threw " + name + " off a cliff using " + attackerItem);
                }
            } else if (m.equals(name + " was doomed to fall")){
                if (random < 50){
                    e.setDeathMessage(name + " was thrown off a cliff");
                }
            } else if (m.equals(name + " hit the ground too hard")) {
                if (random < 33) {
                    e.setDeathMessage(name + " broke their ankles");
                } else if (random < 66) {
                    e.setDeathMessage(name + " fell down the stairs");
                }
            } else if (m.equals(name + " hit the ground too hard while trying to escape " + attacker)) {
                if (random < 50) {
                    e.setDeathMessage(attacker + " broke " + name + "'s ankles");
                }
            } else if (m.equals(name + " fell of some vines") || m.equals(name + " fell off a ladder") || m.equals(name + " fell of some scaffolding")) {
                if (random < 50) {
                    e.setDeathMessage(name + " lost their grip");
                }


                //Elytra
            } else if(m.equals(name + " experienced kinetic energy")) {
                if (random < 25) {
                    e.setDeathMessage(name + " tried to recreate 9/11");
                } else if (random < 50) {
                    e.setDeathMessage(name + " did the Osama classic");
                } else if (random < 75) {
                    e.setDeathMessage(name + " crashed into a wall");
                }
            } else if(m.equals(name + " experienced kinetic energy while trying to escape " + attacker)){
                if(random < 33) {
                    e.setDeathMessage(name + " performed a kamikaze attack while fighting " + attacker);
                } else if (random < 66){
                    e.setDeathMessage((name + " crashed into a wall while trying to escape " + attacker));
                }


                //Explosion
            } else if (m.equals(name + " blew up")) {
                if (random < 25) {
                    e.setDeathMessage(name + " went allahu akbar");
                } else if (random < 50) {
                    e.setDeathMessage(name + " went kaboom!");
                } else if (random < 75) {
                    e.setDeathMessage(name + " forgot to throw the dynamite");
                }
            } else if (m.equals(name + " was blown up by " + attacker)){
                if (random < 25){
                    e.setDeathMessage(name + " got obliterated by " + attacker);
                } else if (random < 50){
                    e.setDeathMessage(name + " went kaboom while fighting " + attacker);
                } else if (random < 75) {
                    e.setDeathMessage(name + " forgot to throw " + attacker + "'s dynamite back");
                }

                //Fire
            } else if (m.equals(name + " burned to death")) {
                if (random < 20) {
                    e.setDeathMessage(name + " got roasted");
                } else if (random < 40) {
                    e.setDeathMessage(name + " got turned into dust");
                } else if (random < 60) {
                    e.setDeathMessage(name + " was cremated");
                } else if (random < 80) {
                    e.setDeathMessage(name + " was cooked to perfection");
                }
            } else if (m.equals(name + " was burned to a crisp while fighting " + attacker)){
                if (random < 25) {
                    e.setDeathMessage(name + " got roasted by " + attacker);
                } else if (random < 50) {
                    e.setDeathMessage(name + " got turned into dust by " + attacker);
                } else if (random < 75) {
                    e.setDeathMessage(attacker + " cremated " + name);
                }
            } else if (m.equals(name + " tried to swim in lava")) {
                if (random < 33) {
                    e.setDeathMessage(name + " got cooked");
                } else if (random < 66) {
                    e.setDeathMessage(name + " got melted");
                }
            } else if (m.equals(name + " tried to swim in lava to escape " + attacker)){
                if(random < 33){
                    e.setDeathMessage(name + " got absolutely cooked by " + attacker);
                } else if (random < 66){
                    e.setDeathMessage(name + " got melted by " + attacker);
                }

                // Falling blocks
            } else if (m.equals (name + " suffocated to death")) {
                if (random < 33) {
                    e.setDeathMessage(name + " forgot breathe air");
                } else if (random < 66) {
                    e.setDeathMessage(name + " was swallowed by the earth");
                }
            } else if (m.equals(name + " was squashed by a falling anvil")) {
                e.setDeathMessage(name + " got sentenced to death");

                //Environment
            }else if (m.equals(name + " was poked to death by a sweet berry bush")) {
                if (random < 50) {
                    e.setDeathMessage(name + " tried to gather berries");
                }
            } else if (m.equals(name + " was struck by lightning")) {
                if (random < 50) {
                    e.setDeathMessage(name + " got tasered");
                }
            } else if (m.equals(name + " was impaled on a stalagmite")) {
                if (random < 50) {
                    e.setDeathMessage(name + " stepped on Lego bricks");
                }
            } else if (m.equals(name + " froze to death")) {
                if (random < 33) {
                    e.setDeathMessage(name + " was turned into an ice cube");
                } else if (random < 66) {
                    e.setDeathMessage(name + " forgot their gloves");
                }
            } else if (m.equals(name + " withered away")) {
                if (random < 50) {
                    e.setDeathMessage(name + " died to the black plague");
                }
            } else if (m.equals(name + " fell out of the world")) {
                if (random < 75 && e.getEntity().getWorld().getEnvironment() != THE_END) {
                    e.setDeathMessage(name + " found out whats below the bedrock");
                } else if (random < 75) {
                    e.setDeathMessage(name + " escaped the matrix");
                }
            } else if (m.equals(name + " starved to death")) {
                if (random < 33) {
                    e.setDeathMessage(name + " did the Africa classic");
                } else if (random < 66) {
                    e.setDeathMessage(name + " forgot their lunchbox");
                }
            } else if (m.equals(name + " was stung to death")) {
                if (random < 50){
                    e.setDeathMessage(name + " was allergic to bees");
                }
            } else if (m.equals(name + " was killed by [Intentional Game Design]")) {
                if (random < 33) {
                    e.setDeathMessage(name + " had a nightmare");
                } else if (random < 66) {
                    e.setDeathMessage(name + " tried to sleep at the wrong place");
                }
            } else if (attackerEntity instanceof Warden || m.contains("was obliterated by a sonically-charged shriek")) {
                if (random < 75) {
                    e.setDeathMessage(name + " woke up sleepy joe");
                }


            //Weapons
            } else if (m.contains("was shot by")) {
                if (random < 75 && name.equals(attacker)) {
                    e.setDeathMessage(name + " gave themselves the bullet");
                } else if (attackerEntity instanceof Pillager && random < 75) {
                    e.setDeathMessage(name + " got shot by a local gang member");

                } else if (random < 15) {
                    e.setDeathMessage(name + " got used as target practise by " + attacker);
                } else if (random < 30) {
                    e.setDeathMessage(name + " got turned into Swiss cheese by " + attacker);
                } else if (random < 45) {
                    e.setDeathMessage(name + " got the JFK classic by " + attacker);
                } else if (random < 60) {
                    e.setDeathMessage(name + " got the Abraham Lincoln classic by " + attacker);
                } else if (random < 75) {
                    e.setDeathMessage(name + " got the Charly Kirk classic by " + attacker);
                } else if (random < 90) {
                    e.setDeathMessage(attacker + " shot " + name + " in the head");
                }
            } else if (m.contains("was smashed by")) {
                if (random < 33) {
                    e.setDeathMessage(attacker + " bonked " + name);
                } else if (random < 66) {
                    e.setDeathMessage(name + " got hammered into the ground by " + attacker);
                } else if (random < 99) {
                    e.setDeathMessage(name + " was dive bombed");
                }
            } else if (m.contains("was impaled by")) {
                if (random < 75) {
                    e.setDeathMessage(name + " got forked by " + attacker);
                }
            } else if (m.contains("was speared by")){
                if(random < 37){
                    e.setDeathMessage(name + " experienced medieval times while fighting " + attacker);
                } else if (random < 75){
                    e.setDeathMessage(name + " lost a lance duel against " + attacker);
                }

            } else if (m.equals(name + " was slain by " + attacker)){
                //custom weapons
                if ((attackerItemType.getType() == Material.NETHERITE_SWORD || attackerItemType.getType() == Material.DIAMOND_SWORD || attackerItemType.getType() == Material.IRON_SWORD) && random < 50) {
                    e.setDeathMessage(name + " got sliced up by " + attacker);
                } else if ((attackerItemType.getType() == Material.DIAMOND_SHOVEL || attackerItemType.getType() == Material.NETHERITE_SHOVEL) && random < 75){
                    e.setDeathMessage(name + " was buried alive by " + attacker);
                } else if ((attackerItemType.getType() == Material.DIAMOND_AXE || attackerItemType.getType() == Material.NETHERITE_AXE || attackerItemType.getType() == Material.IRON_AXE) && random < 75) {
                    e.setDeathMessage(name + " got mistaken for a log by " + attacker);
                } else if ((attackerItemType.getType() == Material.AIR || attackerItemType == null) && random < 75) {
                    e.setDeathMessage(name + " got knocked out by " + attacker);

                    //custom mobs
                } else if (attackerEntity instanceof Zombie && random < 75 && !(attackerEntity instanceof Drowned)) {
                    e.setDeathMessage(name + " lost the 1v1 against the Zombie");
                } else if (attackerEntity instanceof IronGolem && random < 75) {
                    e.setDeathMessage(name + " was found by security");
                } else if (attackerEntity instanceof Piglin && random < 75) {
                    e.setDeathMessage(name + " was torn apart by Gold diggers");
                } else if (attackerEntity instanceof Ghast && random < 75) {
                    e.setDeathMessage(name + " got scared to death");
                } else if (attackerEntity instanceof Goat && random < 75) {
                    e.setDeathMessage(name + " got rammed and died");
                } else if (attackerEntity instanceof Blaze && random < 75) {
                    e.setDeathMessage(name + " got cooked to perfection by a Blaze");
                } else if (attackerEntity instanceof PolarBear && random < 75) {
                    e.setDeathMessage(name + " wanted to pet the fluffy one");
                } else if (attackerEntity instanceof Drowned) {
                    if (random < 37){
                        e.setDeathMessage(name + " got cursed by a sunken sailor");
                    } else if (random < 75) {
                        e.setDeathMessage(name + " was dragged down to the ocean floor");
                    }
                } else if (attackerEntity instanceof Spider) {
                    if (random < 25) {
                        e.setDeathMessage(name + " had arachnophobia");
                    } else if (random < 50) {
                        e.setDeathMessage(name + " walked into a web");
                    } else if (random < 75) {
                        e.setDeathMessage(name + " was bit by a tarantula");
                    }
                } else if (attackerEntity instanceof Breeze) {
                    if (random < 75) {
                        e.setDeathMessage(name + " got blown away");
                    }
                } else if (attackerEntity instanceof Enderman) {
                    if (random < 75) {
                        e.setDeathMessage(name + " lost the stareoff against an Enderman");
                    }
                } else if (attackerEntity instanceof Ravager) {
                    if (random < 25){
                        e.setDeathMessage(name + " got crushed by a Ravager");
                    } else if (random < 75){
                        e.setDeathMessage(name + " got stomped while trying to fight terrorists");
                    }

                //default
                } else if (random < 33){
                    e.setDeathMessage(name + " was murdered by " + attacker);
                } else if (random < 66) {
                    e.setDeathMessage(attacker + " jumped " + name);

            } else if (m.equals(name + " was slain by " + attacker + " using " + attackerItem)){
                if(attackerItemType.getType() == Material.MACE && random < 33){
                    e.setDeathMessage(attacker + " bonked " + name + " using " + attackerItem);


                } else if (random < 33){
                        e.setDeathMessage(name + " was murdered by " + attacker + " using " + attackerItem);
                    } else if (random < 66){
                        e.setDeathMessage(attacker + " jumped " + name + " using " + attackerItem);
                    }
                }
            }

    }
}
