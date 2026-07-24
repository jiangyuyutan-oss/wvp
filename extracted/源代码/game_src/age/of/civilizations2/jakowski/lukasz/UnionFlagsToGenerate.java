// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

class UnionFlagsToGenerate
{
    protected int iID;
    protected List<String> lTags;
    protected UnionFlagsToGenerate_TypesOfAction typeOfAction;
    
    UnionFlagsToGenerate() {
        this.iID = -1;
        this.lTags = new ArrayList<String>();
        this.typeOfAction = UnionFlagsToGenerate_TypesOfAction.ACTIVE_CIV_INFO;
    }
    
    protected final boolean generateFlag(final SpriteBatch oSB) {
        try {
            List<Image> tempFlags = new ArrayList<Image>();
            for (int i = 0; i < this.lTags.size(); ++i) {
                try {
                    Label_0492: {
                        try {
                            tempFlags.add(new Image(new Texture(Gdx.files.internal("game/flagsH/" + this.lTags.get(i) + ".png")), Texture.TextureFilter.Linear));
                        }
                        catch (GdxRuntimeException e) {
                            try {
                                tempFlags.add(new Image(new Texture(Gdx.files.internal("game/flagsH/" + CFG.ideologiesManager.getRealTag(this.lTags.get(i)) + ".png")), Texture.TextureFilter.Linear));
                            }
                            catch (GdxRuntimeException er) {
                                if (CFG.isAndroid()) {
                                    try {
                                        tempFlags.add(new Image(new Texture(Gdx.files.local("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(this.lTags.get(i)) + "/" + CFG.ideologiesManager.getRealTag(this.lTags.get(i)) + "_FLH.png")), Texture.TextureFilter.Linear));
                                    }
                                    catch (GdxRuntimeException erq) {
                                        tempFlags.add(new Image(new Texture(Gdx.files.internal("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(this.lTags.get(i)) + "/" + CFG.ideologiesManager.getRealTag(this.lTags.get(i)) + "_FLH.png")), Texture.TextureFilter.Linear));
                                    }
                                    break Label_0492;
                                }
                                tempFlags.add(new Image(new Texture(Gdx.files.internal("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(this.lTags.get(i)) + "/" + CFG.ideologiesManager.getRealTag(this.lTags.get(i)) + "_FLH.png")), Texture.TextureFilter.Linear));
                            }
                        }
                    }
                }
                catch (GdxRuntimeException ex) {
                    try {
                        Label_0966: {
                            try {
                                tempFlags.add(new Image(new Texture(Gdx.files.internal("game/flags/" + this.lTags.get(i) + ".png")), Texture.TextureFilter.Nearest));
                            }
                            catch (GdxRuntimeException e2) {
                                try {
                                    tempFlags.add(new Image(new Texture(Gdx.files.internal("game/flags/" + CFG.ideologiesManager.getRealTag(this.lTags.get(i)) + ".png")), Texture.TextureFilter.Nearest));
                                }
                                catch (GdxRuntimeException exw) {
                                    if (CFG.isAndroid()) {
                                        try {
                                            tempFlags.add(new Image(new Texture(Gdx.files.local("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(this.lTags.get(i)) + "/" + CFG.ideologiesManager.getRealTag(this.lTags.get(i)) + "_FL.png")), Texture.TextureFilter.Nearest));
                                        }
                                        catch (GdxRuntimeException erq2) {
                                            tempFlags.add(new Image(new Texture(Gdx.files.internal("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(this.lTags.get(i)) + "/" + CFG.ideologiesManager.getRealTag(this.lTags.get(i)) + "_FL.png")), Texture.TextureFilter.Nearest));
                                        }
                                        break Label_0966;
                                    }
                                    tempFlags.add(new Image(new Texture(Gdx.files.internal("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(this.lTags.get(i)) + "/" + CFG.ideologiesManager.getRealTag(this.lTags.get(i)) + "_FL.png")), Texture.TextureFilter.Nearest));
                                }
                            }
                        }
                    }
                    catch (GdxRuntimeException exe) {
                        tempFlags.add(new Image(new Texture(Gdx.files.internal("game/flags/ran.png")), Texture.TextureFilter.Nearest));
                    }
                }
                catch (OutOfMemoryError outOfMemoryError) {}
            }
            if (this.typeOfAction == UnionFlagsToGenerate_TypesOfAction.CIV_ID_SMALL) {
                oSB.setColor(Color.BLACK);
                ImageManager.getImage(Images.pix255_255_255).draw(oSB, 0, ImageManager.getImage(Images.pix255_255_255).getHeight(), 27, 18);
                oSB.setColor(Color.WHITE);
                for (int i = 0; i < tempFlags.size() && i < 4; ++i) {
                    oSB.setShader(AoCGame.shaderAlpha);
                    CFG.unionFlagsToGenerate_Manager.lFlags_Small.get(i).getTexture().bind(2);
                    tempFlags.get(i).getTexture().bind(1);
                    Gdx.gl.glActiveTexture(33984);
                    CFG.unionFlagsToGenerate_Manager.lFlags_Small.get(i).draw(oSB, 0, 0, false, true);
                    oSB.setShader(AoCGame.defaultShader);
                }
                Image tGenerated = new Image(new Texture(ScreenUtils.getFrameBufferPixmap(0, CFG.GAME_HEIGHT - 18, 27, 18)));
                tGenerated.draw(oSB, 0, 0, false, true);
                try {
                    oSB.flush();
                    ScissorStack.popScissors();
                }
                catch (IllegalStateException ex3) {}
                oSB.end();
                oSB.begin();
                oSB.setColor(Color.WHITE);
                tGenerated.getTexture().dispose();
                tGenerated = null;
                tGenerated = new Image(new Texture(ScreenUtils.getFrameBufferPixmap(0, CFG.GAME_HEIGHT - 18, 27, 18)));
                CFG.game.getCiv(this.iID).setFlag(tGenerated);
            }
            else if (this.typeOfAction == UnionFlagsToGenerate_TypesOfAction.ACTIVE_CIV_INFO) {
                oSB.setColor(Color.BLACK);
                ImageManager.getImage(Images.pix255_255_255).draw(oSB, 0, ImageManager.getImage(Images.pix255_255_255).getHeight(), 27, 18);
                oSB.setColor(Color.WHITE);
                for (int i = 0; i < tempFlags.size() && i < 4; ++i) {
                    oSB.setShader(AoCGame.shaderAlpha);
                    CFG.unionFlagsToGenerate_Manager.lFlags_H.get(i).getTexture().bind(2);
                    tempFlags.get(i).getTexture().bind(1);
                    Gdx.gl.glActiveTexture(33984);
                    CFG.unionFlagsToGenerate_Manager.lFlags_H.get(i).draw(oSB, 0, 0, false, true);
                    oSB.setShader(AoCGame.defaultShader);
                }
                Image tGenerated = new Image(new Texture(ScreenUtils.getFrameBufferPixmap(0, CFG.GAME_HEIGHT - 44, 68, 44)));
                tGenerated.draw(oSB, 0, 0, false, true);
                try {
                    oSB.flush();
                    ScissorStack.popScissors();
                }
                catch (IllegalStateException ex4) {}
                oSB.end();
                oSB.begin();
                oSB.setColor(Color.WHITE);
                tGenerated.getTexture().dispose();
                tGenerated = null;
                tGenerated = new Image(new Texture(ScreenUtils.getFrameBufferPixmap(0, CFG.GAME_HEIGHT - 44, 68, 44)));
                CFG.setActiveCivInfoFlag(tGenerated);
            }
            else if (this.typeOfAction == UnionFlagsToGenerate_TypesOfAction.PLAYER_ID) {
                oSB.setColor(Color.BLACK);
                ImageManager.getImage(Images.pix255_255_255).draw(oSB, 0, ImageManager.getImage(Images.pix255_255_255).getHeight(), 27, 18);
                oSB.setColor(Color.WHITE);
                for (int i = 0; i < tempFlags.size() && i < 4; ++i) {
                    oSB.setShader(AoCGame.shaderAlpha);
                    CFG.unionFlagsToGenerate_Manager.lFlags_H.get(i).getTexture().bind(2);
                    tempFlags.get(i).getTexture().bind(1);
                    Gdx.gl.glActiveTexture(33984);
                    CFG.unionFlagsToGenerate_Manager.lFlags_H.get(i).draw(oSB, 0, 0, false, true);
                    oSB.setShader(AoCGame.defaultShader);
                }
                Image tGenerated = new Image(new Texture(ScreenUtils.getFrameBufferPixmap(0, CFG.GAME_HEIGHT - 44, 68, 44)));
                tGenerated.draw(oSB, 0, 0, false, true);
                try {
                    oSB.flush();
                    ScissorStack.popScissors();
                }
                catch (IllegalStateException ex5) {}
                oSB.end();
                oSB.begin();
                oSB.setColor(Color.WHITE);
                tGenerated.getTexture().dispose();
                tGenerated = null;
                tGenerated = new Image(new Texture(ScreenUtils.getFrameBufferPixmap(0, CFG.GAME_HEIGHT - 44, 68, 44)));
                for (int j = 0; j < CFG.game.getPlayersSize(); ++j) {
                    if (CFG.game.getPlayer(j).getCivID() == this.iID) {
                        CFG.game.getPlayer(j).loadPlayersFlag(tGenerated);
                        break;
                    }
                }
            }
            for (int i = 0; i < tempFlags.size(); ++i) {
                tempFlags.get(i).getTexture().dispose();
            }
            tempFlags.clear();
            tempFlags = null;
            return true;
        }
        catch (RuntimeException ex2) {
            return false;
        }
    }
}
