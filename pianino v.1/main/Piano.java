package main;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.JPanel;

import resource.LayoutConstant;

public class Piano extends JPanel {

    private static final int NUM_KEYS = 12;

    private List<PianoKey> pianoKeys;
    private int width;
    private int height;
    private Map<Integer, Integer> keyMap;
    private int activeNotesCount = 0;
    
    public Piano() {
        createKeys();        
        initKeyMap();
        
        height = LayoutConstant.keyFrameHeight + LayoutConstant.pedalPadding +
                 LayoutConstant.pedalHeight;
        setPreferredSize(new Dimension(width, height));
        setFocusable(true);
        addKeyListener(new PianoViewKeyListener());
    }

    private void initKeyMap() {
        keyMap = new HashMap<Integer, Integer>();
        keyMap.put(KeyEvent.VK_Z, 0);
        keyMap.put(KeyEvent.VK_S, 1);
        keyMap.put(KeyEvent.VK_X, 2);
        keyMap.put(KeyEvent.VK_D, 3);
        keyMap.put(KeyEvent.VK_C, 4);
        keyMap.put(KeyEvent.VK_V, 5);
        keyMap.put(KeyEvent.VK_G, 6);
        keyMap.put(KeyEvent.VK_B, 7);
        keyMap.put(KeyEvent.VK_H, 8);
        keyMap.put(KeyEvent.VK_N, 9);
        keyMap.put(KeyEvent.VK_J, 10);
        keyMap.put(KeyEvent.VK_M, 11);
    }
    
    private void createKeys() {
        pianoKeys = new ArrayList<PianoKey>();
        int pianoKeyCurLeft = LayoutConstant.pianoKeyLeft;
        
        for (int i = 0; i < NUM_KEYS; i++) {
            PianoKey pianoKey = new PianoKey(this, i);
            
            if (pianoKey.isChromatic()) {
                pianoKey.setBounds(new Rectangle(
                        pianoKeyCurLeft - LayoutConstant.chromaticKeyWidth / 2,
                        LayoutConstant.pianoKeyTop,
                        LayoutConstant.chromaticKeyWidth,
                        LayoutConstant.chromaticKeyHeight));
            } else {
                pianoKey.setBounds(new Rectangle(
                        pianoKeyCurLeft,
                        LayoutConstant.pianoKeyTop,
                        LayoutConstant.plainKeyWidth,
                        LayoutConstant.plainKeyHeight));
                pianoKeyCurLeft += LayoutConstant.keyLeftOffset;
            }
            
            pianoKey.addListener(new PianoPianoKeyListener());
            pianoKeys.add(pianoKey);
        }
        width = pianoKeyCurLeft;
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        paintKeys(g);
    }
    
    private void paintKeys(Graphics g) {        
        for (int i = 0; i < NUM_KEYS; i++) {
            g.setColor(PianoKey.COLOR_KEY_FRAME);
            g.drawRect(LayoutConstant.keyFrameLeft + i * LayoutConstant.keyLeftOffset,
                       LayoutConstant.keyFrameTop, LayoutConstant.keyFrameWidth - 1,
                       LayoutConstant.keyFrameHeight - 1);
        }
        
        for (PianoKey key: pianoKeys) {
            if (!key.isChromatic()) {
                g.setColor(key.getFillColor());
                Rectangle bounds = key.getBounds();
                g.fillRect(bounds.x, bounds.y, bounds.width, bounds.height);
            }
        }
        
        for (PianoKey key: pianoKeys) {
            if (key.isChromatic()) {
                g.setColor(key.getFillColor());
                Rectangle bounds = key.getBounds();
                g.fillRect(bounds.x, bounds.y, bounds.width, bounds.height);
            }
        }
    }
    
    public int getPianoWidth() {
        return width;
    }
    
    // ВАЖНО: этот метод нужен для PianoKey
    public int getBasePitch() {
        return 48;  // Фиксированная октава (C4)
    }
    
    private class PianoViewKeyListener extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int keyCode = e.getKeyCode();
            if (keyMap.containsKey(keyCode) && activeNotesCount < 3) {
                int keyNum = keyMap.get(keyCode);
                pianoKeys.get(keyNum).setDown(true);
                activeNotesCount++;
            }
        }
        
        @Override
        public void keyReleased(KeyEvent e) {
            int keyCode = e.getKeyCode();
            if (keyMap.containsKey(keyCode)) {
                int keyNum = keyMap.get(keyCode);
                pianoKeys.get(keyNum).setDown(false);
                if (activeNotesCount > 0) {
                    activeNotesCount--;
                }
            }
        }
    }
    
    private class PianoPianoKeyListener implements PianoKeyListener {
        public void pianoKeyNeedsRedraw(PianoKey pianoKey) {
            repaint();
        }
    }
}