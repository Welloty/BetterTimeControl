package bettertimecontrol;

import arc.Events;
import arc.input.KeyCode;
import arc.scene.event.InputEvent;
import arc.scene.event.InputListener;
import arc.scene.ui.Label;
import arc.scene.ui.Slider;
import arc.scene.ui.layout.Table;
import arc.util.Time;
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
    private static final float minGameSpeed = 0f;
    private static final float maxGameSpeed = 3f;
    private static final float defaultGameSpeed = 1f;

    private Table menu;
    private Slider speedSlider;
    private Label speedValue;
    private float gameSpeed = defaultGameSpeed;

    public BetterTimeControlMod() {
        Events.on(ClientLoadEvent.class, event -> createMenu());

        // WorldLoadEvent срабатывает при загрузке карты. ResetEvent — при выходе
        // из игры в главное меню, поэтому окно там не показывается.
        Events.on(WorldLoadEvent.class, event -> {
            setGameSpeed(defaultGameSpeed);
            installGameSpeedProvider();
            setMenuVisible(true);
        });
        Events.on(ResetEvent.class, event -> {
            setMenuVisible(false);
            restoreDefaultTimeProvider();
        });
    }

    private void createMenu() {
        menu = new Table(Styles.black6);
        Table titleBar = new Table(Styles.grayPanel);
        titleBar.add("Управление временем").pad(8f);
        menu.add(titleBar).growX();
        menu.row();

        Table controls = new Table();
        controls.add("Скорость игры").left().padBottom(4f);
        controls.row();

        Table speedRow = new Table();
        speedSlider = new Slider(minGameSpeed, maxGameSpeed, 0.05f, false);
        speedSlider.setValue(gameSpeed);
        speedValue = new Label(formatSpeed(gameSpeed), Styles.defaultLabel);
        speedSlider.changed(() -> {
            setGameSpeed(speedSlider.getValue());
            speedValue.setText(formatSpeed(gameSpeed));
        });
        speedRow.add(speedSlider).width(220f).padRight(8f);
        speedRow.add(speedValue).width(48f).right();
        controls.add(speedRow).growX();
        menu.add(controls).pad(12f);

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

    private void setGameSpeed(float speed) {
        gameSpeed = Math.max(minGameSpeed, Math.min(maxGameSpeed, speed));
        if (speedSlider != null && Math.abs(speedSlider.getValue() - gameSpeed) > 0.001f) {
            speedSlider.setValue(gameSpeed);
        }
        if (speedValue != null) {
            speedValue.setText(formatSpeed(gameSpeed));
        }
    }

    private String formatSpeed(float speed) {
        return Math.round(speed * 100f) + "%";
    }

    private void installGameSpeedProvider() {
        Time.setDeltaProvider(() -> Math.min(arc.Core.graphics.getDeltaTime() * 60f, 3f) * gameSpeed);
    }

    private void restoreDefaultTimeProvider() {
        Time.setDeltaProvider(() -> Math.min(arc.Core.graphics.getDeltaTime() * 60f, 3f));
        setGameSpeed(defaultGameSpeed);
    }

    private void setMenuVisible(boolean visible) {
        if (menu != null) {
            menu.visible = visible;
        }
    }
}
