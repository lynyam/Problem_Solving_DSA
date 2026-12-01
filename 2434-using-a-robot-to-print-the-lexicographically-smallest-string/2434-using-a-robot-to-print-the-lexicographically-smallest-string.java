class Solution {
    public String robotWithString(String s) {
        Map<Character, Integer> count = new HashMap<>();//zza
        for (char c : s.toCharArray()) {
            count.put(c, count.getOrDefault(c, 0) + 1);// {z:2, a:1}
        }
        char minimum = 'a';
        StringBuilder robot = new StringBuilder();
        StringBuilder result = new StringBuilder();
        int i = 0;
        int n = s.length();

        while (i < n) {
            char c = s.charAt(i);//zza
            if (robot.length() == 0) {
                robot.append(c);//z
                count.put(c, count.get(c) - 1);//{z:1, a:1}
                i++;
                continue;
            }
            while (minimum < 'z') {
                if (count.getOrDefault(minimum, 0) > 0)//1
                    break;
                minimum++;
            }
            if (minimum < robot.charAt(robot.length() - 1)) {//a <z
                robot.append(c);//zza
                count.put(c, count.get(c) - 1);//{z:0, a:0}
                i++;
            } else {
                result.append(robot.charAt(robot.length() -1));
                robot.deleteCharAt(robot.length() -1);
            }
        }

        while (robot.length() > 0) {
            result.append(robot.charAt(robot.length() -1));
            robot.deleteCharAt(robot.length() -1);
        }
        return result.toString();
    }
}
