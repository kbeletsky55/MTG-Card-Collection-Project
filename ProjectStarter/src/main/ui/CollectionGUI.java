package ui;

import model.*;
import ui.tabs.*;

import java.awt.FlowLayout;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

import javax.swing.*;

// Phase 4 REFERENCE: WindowEventDemoProject in the Java project tutorials

// REFERENCE: SmartHomeUI in SmartHome project
// CollectionGUI represents the GUI for the collection
public class CollectionGUI extends JFrame implements WindowListener {
    public static final int WIDTH = 600;
    public static final int HEIGHT = 500;
    private static final int CARDS_TAB_INDEX = 0;
    private static final int DECK_TAB_INDEX = 1;
    private static final int CREATURE_TAB_INDEX = 2;
    private static final int SPELL_TAB_INDEX = 3;
    private static final int SAVE_LOAD_TAB_INDEX = 4;

    private JTabbedPane menubar;
    private Collection collection;

    public static void main(String[] args) {
        new CollectionGUI();
    }

    public Collection getCollection() {
        return collection;
    }

    public void setCollection(Collection collection) {
        this.collection = collection;
    }

    // REFERENCE: SmartHomeUI in SmartHome project
    // MODIFIES: this
    // EFFECTS: creates a collectionGUI, loads the cards and displays the gui screen
    // and options
    private CollectionGUI() {

        super("Collection Console");
        setSize(WIDTH, HEIGHT);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(this);

        splashScreen();

        collection = new Collection();
        menubar = new JTabbedPane();
        menubar.setTabPlacement(JTabbedPane.TOP);

        addTabs();
        add(menubar);

        setVisible(true);
    }

    // REFERENCE: I learned how to make a splashscreen from the following link:
    // https://stackoverflow.com/questions/16134549/how-to-make-a-splash-screen-for-gui
    // The image was taken from:
    // https://www.goodfon.com/fantasy/wallpaper-magic-the-gathering-planeswalkers-fantasy.html

    // EFFECTS: displays a splash screen with an image and welcome message
    private void splashScreen() {
        JWindow splashScreen = new JWindow();
        String sep = System.getProperty("file.separator");
        ImageIcon bgImage = new ImageIcon(System.getProperty("user.dir") + sep + "images" + sep + "Planeswalkers.jpg");
        JLabel background = new JLabel(bgImage, SwingConstants.CENTER);
        JPanel panel = new JPanel(new FlowLayout());
        panel.add(background);
        panel.add(new JLabel("Welcome to your Collection!"));
        splashScreen.getContentPane().add(panel);
        splashScreen.setBounds(5, 5, WIDTH, HEIGHT - 60);
        splashScreen.setVisible(true);
        try {
            Thread.sleep(2500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        splashScreen.setVisible(false);
        splashScreen.dispose();
    }

    // REFERENCE: loadTabs method in SmartHomeUI
    // MODIFIES: this
    // EFFECTS: adds Cards and Add tabs to GUI
    private void addTabs() {
        CardsTab cardsTab = new CardsTab(this);
        DeckTab deckTab = new DeckTab(this);
        JPanel creatureTab = new CreatureTab(this, cardsTab);
        JPanel spellTab = new SpellTab(this, cardsTab);
        JPanel saveLoadTab = new SaveLoadTab(this, cardsTab, deckTab.getAddDeckTab());

        menubar.add(cardsTab, CARDS_TAB_INDEX);
        menubar.setTitleAt(CARDS_TAB_INDEX, "Cards");

        menubar.add(deckTab, DECK_TAB_INDEX);
        menubar.setTitleAt(DECK_TAB_INDEX, "Decks");

        menubar.add(creatureTab, CREATURE_TAB_INDEX);
        menubar.setTitleAt(CREATURE_TAB_INDEX, "Creature");

        menubar.add(spellTab, SPELL_TAB_INDEX);
        menubar.setTitleAt(SPELL_TAB_INDEX, "Spell");

        menubar.add(saveLoadTab, SAVE_LOAD_TAB_INDEX);
        menubar.setTitleAt(SAVE_LOAD_TAB_INDEX, "Save/Load");
    }

    // EFFECTS: prints the event log on the console once the window closes
    @Override
    public void windowClosed(WindowEvent e) {
        EventLogPrinter elp = new EventLogPrinter();
        elp.printLog(EventLog.getInstance());
        this.dispose();
    }

    // EFFECTS: disposes of the window
    @Override
    public void windowClosing(WindowEvent e) {
        this.dispose();
    }

    // EFFECTS: does nothing, but must be overwritten because this class implements
    // WindowListener, and we wanted special behaviour on closing
    @Override
    public void windowOpened(WindowEvent e) {
    }

    // EFFECTS: does nothing, but must be overwritten because this class implements
    // WindowListener, and we wanted special behaviour on closing
    @Override
    public void windowIconified(WindowEvent e) {
    }

    // EFFECTS: does nothing, but must be overwritten because this class implements
    // WindowListener, and we wanted special behaviour on closing
    @Override
    public void windowDeiconified(WindowEvent e) {
    }

    // EFFECTS: does nothing, but must be overwritten because this class implements
    // WindowListener, and we wanted special behaviour on closing
    @Override
    public void windowActivated(WindowEvent e) {
    }

    // EFFECTS: does nothing, but must be overwritten because this class implements
    // WindowListener, and we wanted special behaviour on closing
    @Override
    public void windowDeactivated(WindowEvent e) {
    }

}
