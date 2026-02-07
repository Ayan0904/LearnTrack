package com.airtribe.learntrack.customException;

public class EntityNotFoundException extends RuntimeException{


        // Default constructor
        public EntityNotFoundException() {
            super();
        }

        // Constructor with custom message
        public EntityNotFoundException(String message) {
            super(message);
        }

}
