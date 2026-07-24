// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import com.badlogic.gdx.files.FileHandle;
import java.io.IOException;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.Gdx;

class Event_Outcome_FormCivilization extends Event_Outcome
{
    protected int iCivID;
    protected String sTag;
    
    Event_Outcome_FormCivilization() {
        this.iCivID = -1;
        this.sTag = "";
    }
    
    @Override
    protected int getCivID() {
        return this.iCivID;
    }
    
    @Override
    protected void setCivID(final int nCivID) {
        this.iCivID = nCivID;
    }
    
    @Override
    protected String getText() {
        return this.sTag;
    }
    
    @Override
    protected void setText(final String nText) {
        this.sTag = nText;
    }
    
    @Override
    protected boolean updateCivIDAfterRemove(final int nRemovedCivID) {
        if (this.iCivID == nRemovedCivID) {
            this.iCivID = -1;
            return true;
        }
        if (nRemovedCivID < this.iCivID) {
            --this.iCivID;
        }
        return false;
    }
    
    @Override
    protected void outcomeAction() {
        if (this.canMakeAction()) {
            int civAlreadyIsAdded = -1;
            int i = 0;
            while (i < CFG.game.getCivsSize()) {
                if (CFG.game.getCiv(i).getCivTag().equals(this.sTag)) {
                    civAlreadyIsAdded = i;
                    if (CFG.game.getCiv(i).getNumOfProvinces() > 0 || civAlreadyIsAdded == this.getCivID()) {
                        return;
                    }
                    break;
                }
                else {
                    ++i;
                }
            }
            if (civAlreadyIsAdded > 0) {
                final String tempTag = CFG.game.getCiv(this.getCivID()).getCivTag();
                CFG.game.getCiv(this.getCivID()).setCivTag(CFG.game.getCiv(civAlreadyIsAdded).getCivTag());
                CFG.game.getCiv(civAlreadyIsAdded).setCivTag(tempTag);
                CFG.game.getCiv(this.getCivID()).loadFlag();
                CFG.game.getCiv(civAlreadyIsAdded).loadFlag();
                for (int j = 0; j < CFG.game.getCiv(this.getCivID()).getCivRegionsSize(); ++j) {
                    CFG.game.getCiv(this.getCivID()).getCivRegion(j).buildScaleOfText();
                }
                for (int j = 0; j < CFG.game.getCiv(civAlreadyIsAdded).getCivRegionsSize(); ++j) {
                    CFG.game.getCiv(civAlreadyIsAdded).getCivRegion(j).buildScaleOfText();
                }
                int tColor = CFG.game.getCiv(this.getCivID()).getR();
                CFG.game.getCiv(this.getCivID()).setR(CFG.game.getCiv(civAlreadyIsAdded).getR());
                CFG.game.getCiv(civAlreadyIsAdded).setR(tColor);
                tColor = CFG.game.getCiv(this.getCivID()).getG();
                CFG.game.getCiv(this.getCivID()).setG(CFG.game.getCiv(civAlreadyIsAdded).getG());
                CFG.game.getCiv(civAlreadyIsAdded).setG(tColor);
                tColor = CFG.game.getCiv(this.getCivID()).getB();
                CFG.game.getCiv(this.getCivID()).setB(CFG.game.getCiv(civAlreadyIsAdded).getB());
                CFG.game.getCiv(civAlreadyIsAdded).setB(tColor);
                CFG.game.getCiv(this.getCivID()).updateCivilizationIdeology();
                CFG.game.getCiv(civAlreadyIsAdded).updateCivilizationIdeology();
                CFG.gameNewGame.updateFormableCivilizations(this.getCivID());
                CFG.gameNewGame.updateFormableCivilizations(civAlreadyIsAdded);
                for (int k = 0; k < CFG.game.getCiv(this.getCivID()).getNumOfProvinces(); ++k) {
                    CFG.game.getProvince(CFG.game.getCiv(this.getCivID()).getProvinceID(k)).setFromCivID(0);
                }
                for (int k = 0; k < CFG.game.getCiv(civAlreadyIsAdded).getNumOfProvinces(); ++k) {
                    CFG.game.getProvince(CFG.game.getCiv(civAlreadyIsAdded).getProvinceID(k)).setFromCivID(0);
                }
                for (int k = 0; k < CFG.game.getPlayersSize(); ++k) {
                    if (CFG.game.getPlayer(k).getCivID() == this.getCivID() || CFG.game.getPlayer(k).getCivID() == civAlreadyIsAdded) {
                        CFG.game.getPlayer(k).loadPlayersFlag();
                    }
                }
                CFG.eventsManager.swapIDsOfCivs(this.getCivID(), civAlreadyIsAdded);
                if (CFG.game.getActiveProvinceID() >= 0) {
                    final int tID = CFG.game.getActiveProvinceID();
                    CFG.game.setActiveProvinceID(-1);
                    CFG.game.setActiveProvinceID(tID);
                }
            }
            else {
                CFG.game.getCiv(this.getCivID()).setCivTag(this.getText());
                CFG.game.getCiv(this.getCivID()).setCivName(CFG.langManager.getCiv(CFG.game.getCiv(this.getCivID()).getCivTag()));
                CFG.game.getCiv(this.getCivID()).loadFlag();
                for (i = 0; i < CFG.game.getCiv(this.getCivID()).getCivRegionsSize(); ++i) {
                    CFG.game.getCiv(this.getCivID()).getCivRegion(i).buildScaleOfText();
                }
                CFG.game.getCiv(this.getCivID()).updateCivilizationIdeology();
                try {
                    try {
                        try {
                            final FileHandle fileCiv = Gdx.files.internal("game/civilizations/" + this.getText());
                            final Civilization_GameData3 tempCivData = (Civilization_GameData3)CFG.deserialize(fileCiv.readBytes());
                            CFG.game.getCiv(this.getCivID()).setR(tempCivData.getR());
                            CFG.game.getCiv(this.getCivID()).setG(tempCivData.getG());
                            CFG.game.getCiv(this.getCivID()).setB(tempCivData.getB());
                        }
                        catch (GdxRuntimeException e) {
                            final FileHandle fileCiv = Gdx.files.internal("game/civilizations/" + CFG.ideologiesManager.getRealTag(this.getText()));
                            final Civilization_GameData3 tempCivData = (Civilization_GameData3)CFG.deserialize(fileCiv.readBytes());
                            final int tempIdeologyID = CFG.ideologiesManager.getIdeologyID(this.getText());
                            final Color tempColor = CFG.getColorMixed(new Color(tempCivData.getR() / 255.0f, tempCivData.getG() / 255.0f, tempCivData.getB() / 255.0f, 0.775f), new Color(CFG.ideologiesManager.getIdeology(tempIdeologyID).getColor().r, CFG.ideologiesManager.getIdeology(tempIdeologyID).getColor().g, CFG.ideologiesManager.getIdeology(tempIdeologyID).getColor().b, 0.225f));
                            CFG.game.getCiv(this.getCivID()).setR((int)(tempColor.r * 255.0f));
                            CFG.game.getCiv(this.getCivID()).setG((int)(tempColor.g * 255.0f));
                            CFG.game.getCiv(this.getCivID()).setB((int)(tempColor.b * 255.0f));
                        }
                    }
                    catch (GdxRuntimeException ex) {
                        try {
                            final FileHandle fileCiv = Gdx.files.local("game/civilizations/" + this.getText());
                            final Civilization_GameData3 tempCivData = (Civilization_GameData3)CFG.deserialize(fileCiv.readBytes());
                            CFG.game.getCiv(this.getCivID()).setR(tempCivData.getR());
                            CFG.game.getCiv(this.getCivID()).setG(tempCivData.getG());
                            CFG.game.getCiv(this.getCivID()).setB(tempCivData.getB());
                        }
                        catch (GdxRuntimeException e2) {
                            try {
                                final FileHandle fileCiv = Gdx.files.local("game/civilizations/" + CFG.ideologiesManager.getRealTag(this.getText()));
                                final Civilization_GameData3 tempCivData = (Civilization_GameData3)CFG.deserialize(fileCiv.readBytes());
                                final int tempIdeologyID2 = CFG.ideologiesManager.getIdeologyID(this.getText());
                                final Color tempColor2 = CFG.getColorMixed(new Color(tempCivData.getR() / 255.0f, tempCivData.getG() / 255.0f, tempCivData.getB() / 255.0f, 0.775f), new Color(CFG.ideologiesManager.getIdeology(tempIdeologyID2).getColor().r, CFG.ideologiesManager.getIdeology(tempIdeologyID2).getColor().g, CFG.ideologiesManager.getIdeology(tempIdeologyID2).getColor().b, 0.225f));
                                CFG.game.getCiv(this.getCivID()).setR((int)(tempColor2.r * 255.0f));
                                CFG.game.getCiv(this.getCivID()).setG((int)(tempColor2.g * 255.0f));
                                CFG.game.getCiv(this.getCivID()).setB((int)(tempColor2.b * 255.0f));
                            }
                            catch (GdxRuntimeException eee) {
                                try {
                                    if (CFG.isAndroid()) {
                                        try {
                                            final FileHandle fileCiv = Gdx.files.local("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(this.getText()) + "/" + CFG.ideologiesManager.getRealTag(this.getText()));
                                            final Civilization_GameData3 tempCivData = (Civilization_GameData3)CFG.deserialize(fileCiv.readBytes());
                                            CFG.game.getCiv(this.getCivID()).setR(tempCivData.getR());
                                            CFG.game.getCiv(this.getCivID()).setG(tempCivData.getG());
                                            CFG.game.getCiv(this.getCivID()).setB(tempCivData.getB());
                                        }
                                        catch (GdxRuntimeException erq) {
                                            final FileHandle fileCiv = Gdx.files.internal("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(this.getText()) + "/" + CFG.ideologiesManager.getRealTag(this.getText()));
                                            final Civilization_GameData3 tempCivData = (Civilization_GameData3)CFG.deserialize(fileCiv.readBytes());
                                            CFG.game.getCiv(this.getCivID()).setR(tempCivData.getR());
                                            CFG.game.getCiv(this.getCivID()).setG(tempCivData.getG());
                                            CFG.game.getCiv(this.getCivID()).setB(tempCivData.getB());
                                        }
                                    }
                                    else {
                                        final FileHandle fileCiv = Gdx.files.internal("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(this.getText()) + "/" + CFG.ideologiesManager.getRealTag(this.getText()));
                                        final Civilization_GameData3 tempCivData = (Civilization_GameData3)CFG.deserialize(fileCiv.readBytes());
                                        CFG.game.getCiv(this.getCivID()).setR(tempCivData.getR());
                                        CFG.game.getCiv(this.getCivID()).setG(tempCivData.getG());
                                        CFG.game.getCiv(this.getCivID()).setB(tempCivData.getB());
                                    }
                                }
                                catch (GdxRuntimeException ex2) {}
                            }
                        }
                    }
                }
                catch (ClassNotFoundException ex3) {}
                catch (IOException ex4) {}
                CFG.gameNewGame.updateFormableCivilizations(this.getCivID());
                for (i = 0; i < CFG.game.getCiv(this.getCivID()).getNumOfProvinces(); ++i) {
                    CFG.game.getProvince(CFG.game.getCiv(this.getCivID()).getProvinceID(i)).setFromCivID(0);
                }
                if (CFG.game.getActiveProvinceID() >= 0) {
                    final int tID2 = CFG.game.getActiveProvinceID();
                    CFG.game.setActiveProvinceID(-1);
                    CFG.game.setActiveProvinceID(tID2);
                }
            }
        }
    }
    
    protected boolean canMakeAction() {
        try {
            int i = 0;
            while (i < CFG.game.getCivsSize()) {
                if (CFG.game.getCiv(i).getCivTag().equals(this.sTag)) {
                    if (CFG.game.getCiv(i).getNumOfProvinces() > 0) {
                        return false;
                    }
                    break;
                }
                else {
                    ++i;
                }
            }
            return this.getCivID() >= 0 && this.getCivID() < CFG.game.getCivsSize() && !this.sTag.equals("");
        }
        catch (IndexOutOfBoundsException ex) {
            return false;
        }
    }
    
    @Override
    protected List<MenuElement_Hover_v2_Element2> getHoverText() {
        try {
            final List<MenuElement_Hover_v2_Element2> tElements = new ArrayList<MenuElement_Hover_v2_Element2>();
            final List<MenuElement_Hover_v2_Element_Type> tData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
            if (this.canMakeAction()) {
                tData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("FormCivilization") + ": ", CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                tData.add(new MenuElement_Hover_v2_Element_Type_Flag(this.getCivID(), 0, CFG.PADDING));
                tData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getCiv(this.getCivID()).getCivName()));
                tData.add(new MenuElement_Hover_v2_Element_Type_Text(" -> ", CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
                tData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.getCiv(this.getText())));
                tElements.add(new MenuElement_Hover_v2_Element2(tData));
                tData.clear();
            }
            return tElements;
        }
        catch (IndexOutOfBoundsException ex) {}
        catch (NullPointerException ex2) {}
        return new ArrayList<MenuElement_Hover_v2_Element2>();
    }
    
    @Override
    protected String getConditionText() {
        try {
            return CFG.langManager.get("FormCivilization") + ": " + CFG.game.getCiv(this.getCivID()).getCivName() + " -> " + CFG.langManager.getCiv(this.getText());
        }
        catch (IndexOutOfBoundsException ex) {
            return CFG.langManager.get("FormCivilization");
        }
    }
    
    @Override
    protected final void editViewID() {
        CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_EVENTS_OUT_FORM_CIV);
    }
}
