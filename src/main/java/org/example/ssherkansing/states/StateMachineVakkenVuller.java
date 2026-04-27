package org.example.ssherkansing.states;

/**
 * De toestanden die een vakkenvuller doorloopt tijdens het bijvullen van schappen.
 */
public enum StateMachineVakkenVuller {
    IDLE,
    NAAR_MAGAZIJN,
    LADEN,
    NAAR_SCHAP,
    VULLEN
}