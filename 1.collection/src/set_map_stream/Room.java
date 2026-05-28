package set_map_stream;

import java.util.*;

public class Room {
    private List<card> ALLcards = new ArrayList<>();

    {
        String[] colors = {"♠", "♥", "♣", "♦"};
        String[] numbers = {"A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"};
        for (String number : numbers) {
            for (String color : colors) {
                ALLcards.add(new card(number, color));
            }
        }
        ALLcards.add(new card("小王", "🃏"));
        ALLcards.add(new card("大王", "🤡"));
        System.out.println("新牌是:" + ALLcards);
    }

    public void start() {
        Collections.shuffle(ALLcards);
        System.out.println("洗牌后的牌是:" + ALLcards);

        Map<String, List<card>> players = new HashMap<>();
        players.put("玩家1", new ArrayList<>());
        players.put("玩家2", new ArrayList<>());
        players.put("玩家3", new ArrayList<>());

        for (int i = 0; i < ALLcards.size() - 3; i++) {
            card c = ALLcards.get(i);
            switch (i % 3) {
                case 0:
                    players.get("玩家1").add(c);
                    break;
                case 1:
                    players.get("玩家2").add(c);
                    break;
                case 2:
                    players.get("玩家3").add(c);
                    break;
            }
        }

        List<card> last_cards = ALLcards.subList(ALLcards.size() - 3, ALLcards.size());
        System.out.println("底牌是:" + last_cards);

        for (Map.Entry<String, List<card>> entry : players.entrySet()) {
            String name = entry.getKey();
            List<card> cards = entry.getValue();
            sortcard(cards);
            System.out.println(name + "的牌是:" + cards);
        }
    }

    private void sortcard(List<card> cards) {
        cards.sort((o1, o2) -> o1.getCardValue() - o2.getCardValue());
    }
}
