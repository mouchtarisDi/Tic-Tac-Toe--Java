package factory;

import strategy.*;

public class StrategyFactory {

    public static Strategy createStrategy(int choice){
        switch(choice){
            case 1: return new RuleBasedStrategy();
            case 2: return new MinimaxStrategy();
            case 3: return new HeuristicStrategy();
            default: throw new IllegalArgumentException("Invalid choice");
        }
    }
}