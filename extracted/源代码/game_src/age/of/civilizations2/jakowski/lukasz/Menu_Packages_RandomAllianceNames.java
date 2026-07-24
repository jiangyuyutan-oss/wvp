// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.utils.JsonWriter;
import java.io.IOException;
import java.util.Iterator;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.Gdx;
import java.util.ArrayList;
import java.util.List;

class Menu_Packages_RandomAllianceNames extends SliderMenu
{
    private List<String> lTags;
    private List<Boolean> lEnabled;
    
    protected Menu_Packages_RandomAllianceNames() {
        this.lTags = new ArrayList<String>();
        this.lEnabled = new ArrayList<Boolean>();
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        menuElements.add(new Button_Menu_LR_Line(null, -1, 0, 0, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true));
        menuElements.add(new Button_Menu_LR_Line(null, -1, 0, CFG.PADDING, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true));
        try {
            final FileHandle file = Gdx.files.internal("game/alliance_names/Age_of_Civilizations.json");
            final String fileContent = file.readString();
            final Json json = new Json();
            json.setElementType(CFG.ConfigAlliancesData.class, "Data_Random_Alliance_Names", CFG.Data_Random_Alliance_Names.class);
            CFG.ConfigAlliancesData data = new CFG.ConfigAlliancesData();
            data = json.fromJson(CFG.ConfigAlliancesData.class, fileContent);
            int tempI = 0;
            for (final Object e : data.Data_Random_Alliance_Names) {
                final CFG.Data_Random_Alliance_Names tempData = (CFG.Data_Random_Alliance_Names)e;
                menuElements.add(new Button_Menu(this.getPackageName(tempData.Tag), (int)(50.0f * CFG.GUI_SCALE), 0, CFG.BUTTON_HEIGHT * (tempI + 1) + CFG.PADDING * (tempI + 2), CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2, CFG.BUTTON_HEIGHT, true));
                menuElements.add(new Button_Menu_ReflectedBG(this.getPackageName(tempData.Tag), -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2, CFG.BUTTON_HEIGHT * (tempI + 1) + CFG.PADDING * (tempI + 2), CFG.BUTTON_WIDTH * 2, CFG.BUTTON_HEIGHT, true) {
                    @Override
                    protected final Color getColor(final boolean isActive) {
                        return isActive ? new Color(0.941f, 1.0f, 0.0f, 1.0f) : (this.getClickable() ? (this.getCheckboxState() ? new Color(0.396f, 0.576f, 0.012f, 1.0f) : new Color(0.643f, 0.113f, 0.008f, 1.0f)) : new Color(0.674f, 0.09f, 0.066f, 0.5f));
                    }
                });
                menuElements.get(menuElements.size() - 1).setCheckboxState(tempData.Enabled);
                this.lTags.add(tempData.Tag);
                this.lEnabled.add(tempData.Enabled);
                ++tempI;
            }
        }
        catch (GdxRuntimeException ex) {}
        this.initMenuWithBackButton(new SliderMenuTitle(null, CFG.BUTTON_HEIGHT * 3 / 4, false, false), 0, CFG.BUTTON_HEIGHT * 3 / 4, CFG.GAME_WIDTH, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT * 3 / 4, menuElements);
        this.updateLanguage();
    }
    
    @Override
    protected void updateLanguage() {
        this.getMenuElement(0).setText(CFG.langManager.get("Back"));
        this.getMenuElement(1).setText(CFG.langManager.get("CreateNewPackage"));
        for (int i = 3; i < this.getMenuElementsSize(); i += 2) {
            this.getMenuElement(i).setText(((boolean)this.lEnabled.get((i - 2) / 2)) ? CFG.langManager.get("Disable") : CFG.langManager.get("Enable"));
        }
        this.getTitle().setText(CFG.langManager.get("RandomAlliancesNamesPackages"));
    }
    
    @Override
    protected final void actionElement(final int iID) {
        switch (iID) {
            case 0: {
                this.onBackPressed();
                break;
            }
            case 1: {
                CFG.editorAlliancesNames_GameData = new Alliances_Names_GameData();
                CFG.CREATE_PACKAGE_ALLIANCE_NAMES_GAME_DATA_TAG = "" + System.currentTimeMillis() + CFG.extraRandomTag();
                CFG.menuManager.setViewID(Menu.eGAME_EDITOR_ALLIANCE_NAMES_PACKAGE_CREATE);
                break;
            }
            default: {
                if (iID % 2 == 0) {
                    try {
                        CFG.CREATE_PACKAGE_ALLIANCE_NAMES_GAME_DATA_TAG = this.lTags.get((iID - 2) / 2);
                        final FileHandle file = Gdx.files.internal("game/alliance_names/" + CFG.CREATE_PACKAGE_ALLIANCE_NAMES_GAME_DATA_TAG);
                        CFG.editorAlliancesNames_GameData = (Alliances_Names_GameData)CFG.deserialize(file.readBytes());
                        CFG.menuManager.setViewID(Menu.eGAME_EDITOR_ALLIANCE_NAMES_PACKAGE_CREATE);
                    }
                    catch (ClassNotFoundException ex) {}
                    catch (IOException ex2) {}
                    break;
                }
                this.lEnabled.set((iID - 2) / 2, !this.lEnabled.get((iID - 2) / 2));
                this.getMenuElement(iID).setText(((boolean)this.lEnabled.get((iID - 2) / 2)) ? CFG.langManager.get("Disable") : CFG.langManager.get("Enable"));
                this.getMenuElement(iID).setCheckboxState(this.lEnabled.get((iID - 2) / 2));
                CFG.toast.setInView(((boolean)this.lEnabled.get((iID - 2) / 2)) ? CFG.langManager.get("Enabled") : CFG.langManager.get("Disabled"));
                this.updateEnabled((iID - 2) / 2, this.lEnabled.get((iID - 2) / 2));
                break;
            }
        }
    }
    
    private final void updateEnabled(final int i, final boolean nValue) {
        final FileHandle file = Gdx.files.internal("game/alliance_names/Age_of_Civilizations.json");
        final String fileContent = file.readString();
        final Json json = new Json();
        json.setElementType(CFG.ConfigAlliancesData.class, "Data_Random_Alliance_Names", CFG.Data_Random_Alliance_Names.class);
        CFG.ConfigAlliancesData data = new CFG.ConfigAlliancesData();
        data = json.fromJson(CFG.ConfigAlliancesData.class, fileContent);
        final CFG.ConfigAlliancesData configData = new CFG.ConfigAlliancesData();
        configData.Age_of_Civilizations = "Data";
        ArrayList dataList = new ArrayList();
        final CFG.Data_Random_Alliance_Names tempUpdated = (CFG.Data_Random_Alliance_Names) data.Data_Random_Alliance_Names.get(i);
        tempUpdated.Enabled = nValue;
        data.Data_Random_Alliance_Names.set(i, tempUpdated);
        dataList = data.Data_Random_Alliance_Names;
        configData.Data_Random_Alliance_Names = dataList;
        final Json jsonSave = new Json();
        jsonSave.setOutputType(JsonWriter.OutputType.json);
        jsonSave.setElementType(CFG.ConfigAlliancesData.class, "Data_Random_Alliance_Names", CFG.Data_Random_Alliance_Names.class);
        final FileHandle fileSave = Gdx.files.local("game/alliance_names/Age_of_Civilizations.json");
        fileSave.writeString(jsonSave.prettyPrint(configData), false);
    }
    
    private final String getPackageName(final String nTag) {
        try {
            final FileHandle file = Gdx.files.internal("game/alliance_names/" + nTag);
            final Alliances_Names_GameData tempAllianceNamesData = (Alliances_Names_GameData)CFG.deserialize(file.readBytes());
            return tempAllianceNamesData.getPackageName();
        }
        catch (ClassNotFoundException ex) {}
        catch (IOException ex2) {}
        return nTag;
    }
    
    @Override
    protected final void onBackPressed() {
        CFG.menuManager.setViewID(Menu.eGAME_EDITOR);
        CFG.menuManager.setBackAnimation(true);
        CFG.loadRandomAlliancesNames();
    }
}
