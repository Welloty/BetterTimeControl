package bettertimecontrol;

import arc.Events;
import arc.input.KeyCode;
import arc.scene.event.InputEvent;
import arc.scene.event.InputListener;
import arc.scene.ui.layout.Table;
import mindustry.Vars;
import mindustry.game.EventType.ClientLoadEvent;
import mindustry.game.EventType.ResetEvent;
import mindustry.game.EventType.WorldLoadEvent;
import mindustry.mod.Mod;
import mindustry.ui.Styles;

/**
 * Точка входа мода Better Time Control.
 *
 * Создаёт простое перемещаемое окно-заготовку во время игры.
 */
public class BetterTimeControlMod extends Mod {
    private Table menu;

    public BetterTimeControlMod() {
        Events.on(ClientLoadEvent.class, event -> createMenu());

        // WorldLoadEvent срабатывает при загрузке карты. ResetEvent — при выходе
        // из игры в главное меню, поэтому окно там не показывается.
        Events.on(WorldLoadEvent.class, event -> setMenuVisible(true));
        Events.on(ResetEvent.class, event -> setMenuVisible(false));
    }

    private void createMenu() {
        menu = new Table(Styles.black6);
        Table titleBar = new Table(Styles.grayPanel);
        titleBar.add("Управление временем").pad(8f);
        menu.add(titleBar).growX();
        menu.row();
        menu.add("Меню пока без функций").pad(12f);

        // Перетаскивание за верхнюю полоску — одинаково работает мышью и касанием.
        titleBar.addListener(new InputListener() {
            private float pointerX, pointerY;
            private float menuX, menuY;

            @Override
            public boolean touchDown(InputEvent event, float x, float y, int pointer, KeyCode button) {
                pointerX = event.stageX;
                pointerY = event.stageY;
                menuX = menu.x;
                menuY = menu.y;
                return true;
            }

            @Override
            public void touchDragged(InputEvent event, float x, float y, int pointer) {
                menu.setPosition(menuX + event.stageX - pointerX, menuY + event.stageY - pointerY);
            }
        });

        menu.pack();
        menu.setPosition(40f, 180f);
        menu.visible = false;

        // HUD-слой присутствует в игровом интерфейсе, а видимость окна
        // дополнительно контролируется событиями загрузки/сброса карты.
        Vars.ui.hudGroup.addChild(menu);
    }

    private void setMenuVisible(boolean visible) {
        if (menu != null) {
            menu.visible = visible;
        }
    }
}
