import { intro, outro, text } from '@clack/prompts'
import dictionary from './dictionary.json'

main()

async function main() {
  intro('Encode')
  const inputString = await text({
    message: 'Enter a string to be encoded',
  }) as string

  const output: number[] = []

  let subStr = ''
  let temp = 0
  let counter = dictionary.length

  for (let i = 0; i < inputString.length; i++) {
    subStr += inputString[i]
    const x = dictionary.find(item => item.str === subStr)
    if (x) {
      temp = x.code
    }
    else {
      output.push(temp)
      dictionary.push({
        str: subStr,
        code: ++counter,
      })
      subStr = ''
      i--
    }
  }

  output.push(temp)

  outro(`[${output}]`)
  console.log(dictionary.map(x => `${x.str}\t${x.code}`).join('\n'))
}
