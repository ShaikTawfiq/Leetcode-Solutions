class Solution {
    public String discountPrices(String sentence, int discount) {
        String[] words = sentence.split(" ");
        double factor = (100 - discount) / 100.0;
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < words.length; i++) {
            if (i > 0) {
                result.append(' ');
            }
            String word = words[i];
            if (isValidPrice(word)) {
                long price = Long.parseLong(word.substring(1));
                double discounted = price * factor;
                result.append(String.format("$%.2f", discounted));
            } else {
                result.append(word);
            }
        }
        return result.toString();
    }
    private boolean isValidPrice(String word) {
        if (word.length() < 2 || word.charAt(0) != '$') {
            return false;
        }
        for (int i = 1; i < word.length(); i++) {
            char c = word.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        return true;
    }
}