// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Text_Clear extends Text
{
    private int iTurnID;
    private int iLogID;
    
    protected Text_Clear(final int iTurnID, final int iLogID, final int iPosX, final int iPosY, final int iWidth, final int iHeight) {
        this.iTurnID = 0;
        this.iLogID = 0;
        this.typeOfElement = TypeOfElement.TEXT;
        this.iTurnID = iTurnID;
        this.iLogID = iLogID;
        this.setPosX(iPosX);
        this.setPosY(iPosY);
        this.setWidth(iWidth);
        this.setHeight(iHeight);
        this.setText("");
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
    }
    
    @Override
    protected int getCurrent() {
        return this.iLogID;
    }
    
    @Override
    protected int getTextPos() {
        return this.iTurnID;
    }
}
