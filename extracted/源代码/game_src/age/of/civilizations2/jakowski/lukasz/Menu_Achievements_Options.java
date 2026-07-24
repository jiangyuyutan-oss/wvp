// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.files.FileHandle;
import java.util.List;
import java.io.IOException;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.Gdx;
import java.util.ArrayList;

class Menu_Achievements_Options extends SliderMenu
{
    protected Menu_Achievements_Options() {
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        int tY = CFG.PADDING;
        final int tempMenuWidth = CFG.GAME_WIDTH - CFG.PADDING * 4;
        menuElements.add(new Text_Logo("", 0, 0, tY, tempMenuWidth, ImageManager.getImage(Images.gameLogo).getHeight() + CFG.PADDING * 4));
        tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING;
        try {
            final FileHandle file = Gdx.files.local("saves/stats/civ/Age_of_Civilizations");
            final String tempTags = file.readString();
            final String[] tData = tempTags.split(";");
            final List<Integer> sortedIDs = new ArrayList<Integer>();
            final List<Integer> sortedStatsDataIDs = new ArrayList<Integer>();
            final List<Integer> sortedStatsData = new ArrayList<Integer>();
            for (int i = 0; i < tData.length; ++i) {
                try {
                    final Statistics_Civ_GameData tempData = (Statistics_Civ_GameData)CFG.deserialize(Gdx.files.local("saves/stats/civ/" + tData[i]).readBytes());
                    sortedStatsData.add(tempData.getTurns());
                    sortedStatsDataIDs.add(i);
                }
                catch (GdxRuntimeException ex2) {}
                catch (ClassNotFoundException ex3) {}
                catch (IOException ex4) {}
            }
            while (sortedStatsDataIDs.size() > 0) {
                int tBest = 0;
                for (int j = tBest + 1; j < sortedStatsDataIDs.size(); ++j) {
                    if (sortedStatsData.get(tBest) < sortedStatsData.get(j)) {
                        tBest = j;
                    }
                }
                sortedIDs.add(sortedStatsDataIDs.get(tBest));
                sortedStatsData.remove(tBest);
                sortedStatsDataIDs.remove(tBest);
            }
            for (int i = 0; i < sortedIDs.size(); ++i) {
                try {
                    final Statistics_Civ_GameData tempData = (Statistics_Civ_GameData)CFG.deserialize(Gdx.files.local("saves/stats/civ/" + tData[sortedIDs.get(i)]).readBytes());
                    if (CFG.serviceRibbon_Manager.getRequestProvinces_Level(tempData.getConqueredProvinces()) - 1 >= 0 || CFG.serviceRibbon_Manager.getRequestTurns_Level(tempData.getTurns()) - 1 >= 0 || CFG.serviceRibbon_Manager.getRequestRecruitedArmy_Level(tempData.getRecruitedArmy()) - 1 >= 0) {
                        menuElements.add(new Text_AchievementCiv(tempData.sTag, 0, tY, tempMenuWidth, tempData.sTag, tempData.getGamesWon() > 0));
                        tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING;
                        int k;
                        for (int tempLevel = k = CFG.serviceRibbon_Manager.getRequestProvinces_Level(tempData.getConqueredProvinces()) - 1; k >= 0; --k) {
                            menuElements.add(new Text_ServiceRibbon(CFG.langManager.get("ConqueredProvinces") + ": ", 0, tY, tempMenuWidth, tempData.sTag, k, (k == tempLevel) ? tempData.getConqueredProvinces() : CFG.serviceRibbon_Manager.getRequestProvinces(k), 0));
                            tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING;
                        }
                        for (int tempLevel = k = CFG.serviceRibbon_Manager.getRequestRecruitedArmy_Level(tempData.getRecruitedArmy()) - 1; k >= 0; --k) {
                            menuElements.add(new Text_ServiceRibbon(CFG.langManager.get("RecruitedArmy") + ": ", 0, tY, tempMenuWidth, tempData.sTag, k, (k == tempLevel) ? tempData.getRecruitedArmy() : CFG.serviceRibbon_Manager.getRequestRecruitedArmy(k), 1));
                            tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING;
                        }
                        for (int tempLevel = k = CFG.serviceRibbon_Manager.getRequestTurns_Level(tempData.getTurns()) - 1; k >= 0; --k) {
                            menuElements.add(new Text_ServiceRibbon(CFG.langManager.get("Turns") + ": ", 0, tY, tempMenuWidth, tempData.sTag, k, (k == tempLevel) ? tempData.getTurns() : CFG.serviceRibbon_Manager.getRequestTurns(k), 2));
                            tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING;
                        }
                    }
                }
                catch (GdxRuntimeException ex5) {}
                catch (ClassNotFoundException ex6) {}
                catch (IOException ex7) {}
            }
        }
        catch (GdxRuntimeException ex) {
            menuElements.add(new Text_Scale(CFG.langManager.get("-----"), -1, 0, tY, tempMenuWidth, CFG.BUTTON_HEIGHT, 0.75f));
            menuElements.get(menuElements.size() - 1).setClickable(false);
        }
        this.initMenu(null, CFG.PADDING * 2, CFG.BUTTON_HEIGHT * 3 / 4 + CFG.PADDING * 2, tempMenuWidth, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT * 3 / 4 - CFG.BUTTON_HEIGHT - CFG.PADDING * 4, menuElements);
        this.updateLanguage();
    }
    
    @Override
    protected void updateLanguage() {
        this.getMenuElement(0).setText(CFG.langManager.get("MapType"));
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        CFG.drawRect_NewGameBox_EDGE(oSB, this.getPosX() - 2 + iTranslateX, this.getPosY() - 2 + iTranslateY, this.getWidth() + 4, this.getHeight() + 4);
        oSB.setColor(new Color(CFG.COLOR_GRADIENT_TITLE_BLUE.r, CFG.COLOR_GRADIENT_TITLE_BLUE.g, CFG.COLOR_GRADIENT_TITLE_BLUE.b, 0.075f));
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), this.getHeight());
        oSB.setColor(Color.WHITE);
        super.draw(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
    }
    
    @Override
    protected void drawScrollPos(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        if (sliderMenuIsActive) {
            super.drawScrollPos(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        }
    }
    
    @Override
    protected final void actionElement(final int iID) {
        this.getMenuElement(iID).actionElement(iID);
    }
}
