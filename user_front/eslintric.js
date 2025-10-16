module.exports = {
    root: true,
    env: {
      node: true,
      browser: true,
    },
    extends: [
      "plugin:vue/vue3-recommended",
      "eslint:recommended",
    ],
    parserOptions: {
      parser: "@babel/eslint-parser",
      requireConfigFile: false,
    },
    globals: {
      defineProps: "readonly",
      defineEmits: "readonly",
      defineExpose: "readonly",
      withDefaults: "readonly",
    },
    rules: {
      // 你可以在这里自定义规则
    },
  };
  