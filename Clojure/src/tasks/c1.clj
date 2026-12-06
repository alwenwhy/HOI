(ns tasks.c1)

(defn extend-word [alphabet word] 
  (map (fn [letter] (str word letter)) 
       (remove (fn [letter] (= letter (str (last word)))) 
               alphabet)))

(defn extend-all [alphabet words] 
  (reduce concat 
          '() 
          (map (fn [word] (extend-word alphabet word)) 
               words)))

(defn all-words [alphabet n] 
  (reduce (fn [words _] (extend-all alphabet words)) 
          '("") 
          (range n)))