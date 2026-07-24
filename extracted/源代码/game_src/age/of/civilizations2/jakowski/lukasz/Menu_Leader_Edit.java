// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.files.FileHandle;
import java.io.OutputStream;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.io.IOException;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.List;
import com.badlogic.gdx.graphics.Color;
import java.util.ArrayList;

class Menu_Leader_Edit extends SliderMenu
{
    protected Menu_Leader_Edit() {
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        menuElements.add(new Button_Game(null, -1, CFG.PADDING, CFG.PADDING, true));
        menuElements.add(new Button_Game(null, -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH - CFG.PADDING, CFG.PADDING, true));
        menuElements.add(new Minimap(CFG.GAME_WIDTH - CFG.map.getMapBG().getMinimapWidth(), CFG.GAME_HEIGHT - CFG.map.getMapBG().getMinimapHeight()));
        menuElements.add(new Text(null, -1, CFG.BUTTON_WIDTH + CFG.PADDING * 2, 0, CFG.GAME_WIDTH - (CFG.BUTTON_WIDTH + CFG.PADDING * 2) * 2, CFG.BUTTON_HEIGHT + CFG.PADDING * 2) {
            @Override
            protected Color getColor(final boolean isActive) {
                return isActive ? new Color(0.56f, 0.56f, 0.56f, 1.0f) : (this.getClickable() ? (this.getIsHovered() ? new Color(0.68f, 0.68f, 0.68f, 1.0f) : new Color(CFG.COLOR_TEXT_CNG_TOP_SCENARIO_NAME.r, CFG.COLOR_TEXT_CNG_TOP_SCENARIO_NAME.g, CFG.COLOR_TEXT_CNG_TOP_SCENARIO_NAME.b, 0.95f)) : new Color(0.78f, 0.78f, 0.78f, 0.7f));
            }
        });
        this.initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements);
        this.updateLanguage();
    }
    
    @Override
    protected void updateLanguage() {
        this.getMenuElement(0).setText(CFG.langManager.get("Back"));
        this.getMenuElement(1).setText(CFG.langManager.get("Save"));
        this.getMenuElement(3).setText(CFG.langManager.get("AddNewLeader"));
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        CFG.drawEditorTitle_Edge_R_Reflected(oSB, iTranslateX, iTranslateY, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT + CFG.PADDING * 2);
        super.draw(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
    }
    
    @Override
    protected final void actionElement(final int iID) {
        switch (iID) {
            case 0: {
                this.onBackPressed();
                CFG.brushTool = false;
                CFG.menuManager.setViewID(Menu.eGAME_LEADERS);
                CFG.menuManager.setBackAnimation(true);
            }
            case 1: {
                CFG.menuManager.saveLeader_Edit_Data();
                if (CFG.leader_GameData.getLeaderOfCiv().getName().length() < 1) {
                    CFG.toast.setInView("-- " + CFG.langManager.get("Name") + " --", CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
                    CFG.toast.setTimeInView(6000);
                    break;
                }
                if (CFG.leader_GameData.getCivsSize() == 0) {
                    CFG.toast.setInView("-- " + CFG.langManager.get("Civilizations") + " --", CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
                    CFG.toast.setTimeInView(6000);
                    break;
                }
                this.saveLeader();
                this.onBackPressed();
                CFG.brushTool = false;
                CFG.menuManager.setViewID(Menu.eGAME_LEADERS);
                CFG.menuManager.setBackAnimation(true);
                break;
            }
            case 2: {
                CFG.map.getMapCoordinates().centerToMinimapClick(Touch.getMousePosX() - this.getMenuElement(iID).getPosX() - this.getPosX(), Touch.getMousePosY() - this.getMenuElement(iID).getPosY() - this.getMenuPosY());
                break;
            }
        }
    }
    
    private final void saveLeader() {
        final OutputStream os = null;
        try {
            final FileHandle fileData = Gdx.files.local("game/leaders/" + CFG.leader_GameData.getLeaderOfCiv().getTag());
            fileData.writeBytes(CFG.serialize(CFG.leader_GameData), false);
        }
        catch (IOException ex2) {}
        finally {
            if (os != null) {
                try {
                    os.close();
                }
                catch (Exception ex3) {}
            }
        }
        try {
            FileHandle file;
            if (CFG.readLocalFiles()) {
                file = Gdx.files.local("game/leaders/Age_of_Civilizations");
            }
            else {
                file = Gdx.files.internal("game/leaders/Age_of_Civilizations");
            }
            final String tempTags = file.readString();
            if (tempTags.indexOf(CFG.leader_GameData.getLeaderOfCiv().getTag()) < 0) {
                final FileHandle fileSave = Gdx.files.local("game/leaders/Age_of_Civilizations");
                fileSave.writeString(tempTags + CFG.leader_GameData.getLeaderOfCiv().getTag() + ";", false);
            }
            else {
                final String[] tempTagsSplited = tempTags.split(";");
                boolean tAdd = true;
                for (int i = 0, iSize = tempTagsSplited.length; i < iSize; ++i) {
                    if (tempTagsSplited[i].equals(CFG.leader_GameData.getLeaderOfCiv().getTag())) {
                        tAdd = false;
                        break;
                    }
                }
                if (tAdd) {
                    final FileHandle fileSave2 = Gdx.files.local("game/leaders/Age_of_Civilizations");
                    fileSave2.writeString(tempTags + CFG.leader_GameData.getLeaderOfCiv().getTag() + ";", false);
                }
            }
        }
        catch (GdxRuntimeException ex) {
            final FileHandle fileSave3 = Gdx.files.local("game/leaders/Age_of_Civilizations");
            fileSave3.writeString(CFG.leader_GameData.getLeaderOfCiv().getTag() + ";", false);
        }
    }
}
