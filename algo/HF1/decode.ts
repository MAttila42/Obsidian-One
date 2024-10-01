import { intro, outro, text } from '@clack/prompts'
import dictionary from './dictionary.json'

main()

async function main() {
  intro('Decode')
  const inputStr = await text({
    message: 'Enter a list to be decoded',
  }) as string
  const inputCode: number[] = JSON.parse(inputStr)

  let output = ''
  let counter = dictionary.length

  for (let i = 0; i < inputCode.length; i++) {
    const x = dictionary.find(item => item.code === inputCode[i])
    if (x) {
      output += x.str
      if (i !== 0) {
        dictionary.push({
          str: dictionary.find(item => item.code === inputCode[i - 1])?.str + x.str[0],
          code: ++counter,
        })
      }
    }
    else {
      const y = dictionary.find(item => item.code === inputCode[i - 1])
      const newStr = y?.str as string + y?.str[0]
      output += newStr
      dictionary.push({
        str: newStr,
        code: ++counter,
      })
    }
  }

  outro(output)
  console.log(dictionary.map(x => `${x.str}\t${x.code}`).join('\n'))
}
